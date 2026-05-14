package controllers;

import dao.BookDAO;
import dao.BorrowDAO;
import dao.StudentDAO;
import java.net.URL;
import java.sql.Date;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import models.Book;
import models.Borrow;
import models.Student;

public class BorrowController implements Initializable {

    @FXML
    private ComboBox<Integer> booksCombobox;

    @FXML
    private ComboBox<Integer> studentsCombobox;

    @FXML
    private DatePicker borrowDate;

    @FXML
    private DatePicker returnDate;

    @FXML
    private CheckBox status;

    @FXML
    private TableView<Borrow> table;

    @FXML
    private TableColumn<Borrow, Integer> borrowIdTC;

    @FXML
    private TableColumn<Borrow, Integer> bookIdTC;

    @FXML
    private TableColumn<Borrow, Integer> studentIdTC;

    @FXML
    private TableColumn<Borrow, String> borrowDateTC;

    @FXML
    private TableColumn<Borrow, String> returnDateTC;

    @FXML
    private TableColumn<Borrow, Boolean> statusTC;

    private BookDAO bookdao = new BookDAO();
    private StudentDAO studentdao = new StudentDAO();
    private BorrowDAO borrowdao = new BorrowDAO();

    @Override
    public void initialize(URL url, ResourceBundle rb) {

        borrowIdTC.setCellValueFactory(new PropertyValueFactory<Borrow, Integer>("borrowId"));
        bookIdTC.setCellValueFactory(new PropertyValueFactory<Borrow, Integer>("bookId"));
        studentIdTC.setCellValueFactory(new PropertyValueFactory<Borrow, Integer>("studentId"));
        borrowDateTC.setCellValueFactory(new PropertyValueFactory<Borrow, String>("borrowDate"));
        returnDateTC.setCellValueFactory(new PropertyValueFactory<Borrow, String>("returnDate"));
        statusTC.setCellValueFactory(new PropertyValueFactory<Borrow, Boolean>("status"));

        List<Integer> bookIds = bookdao.getAllbooksids();
        booksCombobox.getItems().addAll(bookIds);

        List<Integer> studentIds = studentdao.getAllStudentsids();
        studentsCombobox.getItems().addAll(studentIds);

        table.getSelectionModel().selectedItemProperty().addListener(
                (observable, oldValue, newValue) -> {
                    if (newValue == null) {
                        return;
                    }

                    booksCombobox.setValue(newValue.getBookId());
                    studentsCombobox.setValue(newValue.getStudentId());

                    if (newValue.getBorrowDate() != null
                            && !newValue.getBorrowDate().isEmpty()) {
                        borrowDate.setValue(LocalDate.parse(newValue.getBorrowDate()));
                    } else {
                        borrowDate.setValue(null);
                    }

                    if (newValue.getReturnDate() != null
                            && !newValue.getReturnDate().isEmpty()) {
                        returnDate.setValue(LocalDate.parse(newValue.getReturnDate()));
                    } else {
                        returnDate.setValue(null);
                    }

                    status.setSelected(newValue.getStatus());
                }
        );
    }

    @FXML
    private void viewHandle(ActionEvent event) {
        List<Borrow> borrows = borrowdao.findAll();
        table.getItems().setAll(borrows);
    }

    @FXML
    private void borrowHandle(ActionEvent event) {
        if (!borrowValidator()) {
            showWarningAlert(
                    "Invalid Input",
                    "Missing Data",
                    "Please select book ID, student ID, and borrow date."
            );
            return;
        }

        int bookId = booksCombobox.getValue();
        int studentId = studentsCombobox.getValue();

        Book book = bookdao.findById(bookId);
        Student student = studentdao.findById(studentId);

        if (book == null || student == null) {
            showWarningAlert(
                    "Invalid Data",
                    "Book or Student Not Found",
                    "Please check the selected IDs."
            );
            return;
        }

        Date bd = Date.valueOf(borrowDate.getValue());

        Borrow borrow = new Borrow(student, book, bd);

        boolean success = borrowdao.insertOne(borrow);

        if (success) {
            clear();
            viewHandle(event);
            showInfoAlert("Success", "Borrow added successfully.");
        } else {
            showWarningAlert("Error", "Add Failed", "Borrow could not be added.");
        }
    }

    @FXML
    private void returnHandle(ActionEvent event) {
        Borrow selectedBorrow = table.getSelectionModel().getSelectedItem();

        if (selectedBorrow == null) {
            showWarningAlert(
                    "No Selection",
                    "No Record Selected",
                    "Please select a borrow record from the table."
            );
            return;
        }

        if (returnDate.getValue() == null || !status.isSelected()) {
            showWarningAlert(
                    "Invalid Input",
                    "Missing Data",
                    "Please select return date and check returned status."
            );
            return;
        }

        selectedBorrow.setReturnDateValue(Date.valueOf(returnDate.getValue()));
        selectedBorrow.setStatus(status.isSelected());

        boolean success = borrowdao.updateOne(selectedBorrow);

        if (success) {
            clear();
            viewHandle(event);
            showInfoAlert("Success", "Book returned successfully.");
        } else {
            showWarningAlert("Error", "Update Failed", "Borrow could not be updated.");
        }
    }

    @FXML
    private void deleteHandle(ActionEvent event) {
        Borrow selectedBorrow = table.getSelectionModel().getSelectedItem();

        if (selectedBorrow == null) {
            showWarningAlert(
                    "No Selection",
                    "No Record Selected",
                    "Please select a borrow record from the table."
            );
            return;
        }

        boolean confirmed = showConfirmationAlert(
                "Delete Confirmation",
                "Are you sure?",
                "Do you want to delete this borrow record?"
        );

        if (confirmed) {
            boolean success = borrowdao.deleteOne(selectedBorrow);

            if (success) {
                clear();
                viewHandle(event);
                showInfoAlert("Success", "Borrow record deleted successfully.");
            } else {
                showWarningAlert("Error", "Delete Failed", "Borrow could not be deleted.");
            }
        }
    }

    @FXML
    private void borrowedBooksHandle(ActionEvent event) {
        List<Borrow> borrowedBooks = borrowdao.findBorrowedBooks();
        table.getItems().setAll(borrowedBooks);

        if (borrowedBooks.isEmpty()) {
            showInfoAlert("No Data", "There are no borrowed books currently.");
        }
    }

    @FXML
    private void searchbyIds(ActionEvent event) {
        Integer bookId = booksCombobox.getValue();
        Integer studentId = studentsCombobox.getValue();

        if (bookId == null || studentId == null) {
            showWarningAlert(
                    "Invalid Search",
                    "Missing Data",
                    "Please select both book ID and student ID."
            );
            return;
        }

        List<Borrow> results = borrowdao.searchByBookAndStudentId(bookId, studentId);
        table.getItems().setAll(results);

        if (results.isEmpty()) {
            showInfoAlert("No Results", "No borrow records found for the selected IDs.");
        }
    }

    private boolean borrowValidator() {
        return booksCombobox.getValue() != null
                && studentsCombobox.getValue() != null
                && borrowDate.getValue() != null;
    }

    private void clear() {
        booksCombobox.setValue(null);
        studentsCombobox.setValue(null);
        borrowDate.setValue(null);
        returnDate.setValue(null);
        status.setSelected(false);
        table.getSelectionModel().clearSelection();
    }

    private void showWarningAlert(String title, String header, String message) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle(title);
        alert.setHeaderText(header);
        alert.setContentText(message);
        alert.showAndWait();
    }

    private void showInfoAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    private boolean showConfirmationAlert(String title, String header, String message) {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle(title);
        alert.setHeaderText(header);
        alert.setContentText(message);

        Optional<ButtonType> result = alert.showAndWait();

        return result.isPresent() && result.get() == ButtonType.OK;
    }
}

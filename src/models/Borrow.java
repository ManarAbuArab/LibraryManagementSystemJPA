package models;

import java.io.Serializable;
import java.sql.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

@Entity
@Table(name = "borrow")
public class Borrow implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "borrow_id")
    private int borrowId;

    @ManyToOne
    @JoinColumn(name = "student_id")
    private Student student;

    @ManyToOne
    @JoinColumn(name = "book_id")
    private Book book;

    @Column(name = "borrow_date")
    private Date borrowDate;

    @Column(name = "return_date")
    private Date returnDate;

    @Column(name = "status")
    private boolean status;

    public Borrow() {
    }

    public Borrow(Student student, Book book, Date borrowDate) {
        this.student = student;
        this.book = book;
        this.borrowDate = borrowDate;
        this.returnDate = null;
        this.status = false;
    }

    public Borrow(int borrowId, Student student, Book book,
                  Date borrowDate, Date returnDate, boolean status) {
        this.borrowId = borrowId;
        this.student = student;
        this.book = book;
        this.borrowDate = borrowDate;
        this.returnDate = returnDate;
        this.status = status;
    }

    public int getBorrowId() {
        return borrowId;
    }

    public void setBorrowId(int borrowId) {
        this.borrowId = borrowId;
    }

    public Student getStudent() {
        return student;
    }

    public void setStudent(Student student) {
        this.student = student;
    }

    public Book getBook() {
        return book;
    }

    public void setBook(Book book) {
        this.book = book;
    }

    public Date getBorrowDateValue() {
        return borrowDate;
    }

    public void setBorrowDateValue(Date borrowDate) {
        this.borrowDate = borrowDate;
    }

    public Date getReturnDateValue() {
        return returnDate;
    }

    public void setReturnDateValue(Date returnDate) {
        this.returnDate = returnDate;
    }

    public String getBorrowDate() {
        if (borrowDate == null) {
            return null;
        }
        return borrowDate.toString();
    }

    public void setBorrowDate(String borrowDate) {
        if (borrowDate == null || borrowDate.isEmpty()) {
            this.borrowDate = null;
        } else {
            this.borrowDate = Date.valueOf(borrowDate);
        }
    }

    public String getReturnDate() {
        if (returnDate == null) {
            return null;
        }
        return returnDate.toString();
    }

    public void setReturnDate(String returnDate) {
        if (returnDate == null || returnDate.isEmpty()) {
            this.returnDate = null;
        } else {
            this.returnDate = Date.valueOf(returnDate);
        }
    }

    public boolean getStatus() {
        return status;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }

    public int getStudentId() {
        if (student == null) {
            return 0;
        }
        return student.getStudentId();
    }

    public int getBookId() {
        if (book == null) {
            return 0;
        }
        return book.getBookId();
    }

    @Override
    public String toString() {
        return "borrowId=" + borrowId
                + ", studentId=" + getStudentId()
                + ", bookId=" + getBookId()
                + ", borrowDate=" + getBorrowDate()
                + ", returnDate=" + getReturnDate()
                + ", status=" + status + "\n";
    }
}
package app;

import config.JPAUtil;
import java.io.File;
import java.net.URL;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) throws Exception {

        URL fxmlUrl = getClass().getResource("/views/Borrow.fxml");

        if (fxmlUrl == null) {
            fxmlUrl = new File("src/views/Borrow.fxml").toURI().toURL();
        }

        Parent root = FXMLLoader.load(fxmlUrl);

        Scene scene = new Scene(root);

        URL cssUrl = getClass().getResource("/styles/BorrowFormStyle.css");

        if (cssUrl != null) {
            scene.getStylesheets().add(cssUrl.toExternalForm());
        } else {
            File cssFile = new File("src/styles/BorrowFormStyle.css");
            if (cssFile.exists()) {
                scene.getStylesheets().add(cssFile.toURI().toString());
            }
        }

        stage.setScene(scene);
        stage.setTitle("Library Management System - JPA");
        stage.show();
    }

    @Override
    public void stop() {
        JPAUtil.close();
    }
}
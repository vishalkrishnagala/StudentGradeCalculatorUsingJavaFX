package javaapplication1;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.stage.Stage;

public class NewStudentGradeCalculator extends Application {

    @Override
    public void start(Stage stage) {
        try {

            Parent root = FXMLLoader.load(
                    getClass().getResource("FXML.fxml"));

            Scene scene = new Scene(root);

            scene.getStylesheets().add(
                    getClass().getResource("fxml.css").toExternalForm());

            stage.setTitle("Student Grade Management System");

            try {
                stage.getIcons().add(
                        new Image(getClass().getResourceAsStream("appphoto.jpg")));
            } catch (Exception e) {
                // Ignore if icon is not available
            }

            stage.setScene(scene);

            stage.setMinWidth(1200);
            stage.setMinHeight(750);

            stage.setWidth(1300);
            stage.setHeight(800);

            stage.setResizable(true);

            stage.centerOnScreen();

            stage.show();

        } catch (Exception e) {

            e.printStackTrace();

        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
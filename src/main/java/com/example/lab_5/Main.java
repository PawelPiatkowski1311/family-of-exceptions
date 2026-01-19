package com.example.lab_5;

import com.example.lab_5.Exceptions.OperationException;
import com.example.lab_5.Exceptions.Validator;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;


public class Main extends Application {
    @Override
    public void start(Stage stage) {
        TextField firstnameField = new TextField();
        firstnameField.setPromptText("Imię");

        TextField lastnameField = new TextField();
        lastnameField.setPromptText("Nazwisko");

        VBox root = getVBox(firstnameField, lastnameField);

        stage.setTitle("Formularz JavaFX");
        stage.setScene(new Scene(root, 300, 200));
        stage.show();
    }

    private VBox getVBox(TextField firstnameField, TextField lastnameField) {
        Button button = new Button("Zatwierdź");

        button.setOnAction(_ -> {
            try {
                Validator.check(firstnameField.getText(), "Imię", 255);
                Validator.check(lastnameField.getText(), "Nazwisko", 255);

                showInfo();

            } catch (OperationException ex) {
                showError(ex.getMessage());
            }
        });

        VBox root = new VBox(10, firstnameField, lastnameField, button);
        root.setPadding(new Insets(15));
        return root;
    }

    private void showError(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        popup(alert, "Błąd walidacji", message);
    }

    private void showInfo() {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        popup(alert, "Informacja", "Dane poprawne");
    }

    private void popup(Alert alert, String informationType, String message) {
        alert.setTitle(informationType);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    static void main() {
        launch();
    }
}

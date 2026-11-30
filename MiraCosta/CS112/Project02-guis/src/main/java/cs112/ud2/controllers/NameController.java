package cs112.ud2.controllers;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;

public class NameController {

    @FXML
    private TextField characterNameField;

    @FXML
    void NextButtonAction(ActionEvent event) {
        String name = characterNameField.getText();
        if (name == null || name.trim().isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Input Error");
            alert.setHeaderText(null);
            alert.setContentText("Character name cannot be empty.");
            alert.showAndWait();
        } else {
            System.out.println("Character name: " + name);
            // Continue to next scene
        }
    }
}

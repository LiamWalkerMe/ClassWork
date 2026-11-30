package cs112.ud2.controllers;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.stage.Stage;

public class StartController {
    @FXML
    private Button StartButton;

    @FXML
    private Button QuitButton;

    @FXML
    void StartButtonAction(ActionEvent event) {
        // Code to switch scenes or start something
        System.out.println("Start button clicked");
    }

    @FXML
    public void QuitButtonAction(ActionEvent event) {
        // Close the application
        Stage stage = (Stage) QuitButton.getScene().getWindow();
        stage.close();
    }
}
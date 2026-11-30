package cs112.ud3.controllers;

import cs112.ud3.MainApplication;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.stage.Stage;

import java.io.IOException;

public class StartController {

    @FXML
    private Button StartButton;

    @FXML
    private Button QuitButton;

    @FXML
    void StartButtonAction(ActionEvent event) throws IOException{
        //Move to Name View
        FXMLLoader loader = new FXMLLoader();
        loader.setLocation(MainApplication.class.getResource("name-view.fxml"));
        Parent nameViewParent = loader.load();

        //Display Scene
        Stage stage = (Stage) ((Node)event.getSource()).getScene().getWindow();
        stage.setScene(new Scene(nameViewParent));
        stage.setResizable(false);
        stage.show();
        System.out.println("Name View Loaded");


    }

    @FXML
    public void QuitButtonAction(ActionEvent event) {
        // Close the application
        Stage stage = (Stage) QuitButton.getScene().getWindow();
        stage.close();
    }
}
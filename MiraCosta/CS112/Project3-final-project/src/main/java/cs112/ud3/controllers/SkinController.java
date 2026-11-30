package cs112.ud3.controllers;

import cs112.ud3.character.GameCharacter;
import cs112.ud3.MainApplication;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.io.IOException;

public class SkinController {

    private GameCharacter gameCharacter;

    protected  void initGameCharacterData(GameCharacter gameCharacter) {
        this.gameCharacter = gameCharacter;
        SelectLabel.setText("Select " + gameCharacter.getName() + "'s Skin Tone:");
    }

    @FXML
    private Label SkinToneStatus;


    @FXML
    private Label SelectLabel;

    @FXML
    private Button SkinColor1Button;

    @FXML
    private Button SkinColor2Button;

    @FXML
    private Button SkinColor3Button;

    @FXML
    private Button SkinColor4Button;

    @FXML
    private Button SkinColor5Button;

    @FXML
    private Button SkinColor6Button;


    @FXML
    void NextButtonAction(ActionEvent event) throws IOException {

        if(gameCharacter.getSkinTone() == 0) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Input Error");
            alert.setHeaderText(null);
            alert.setContentText("A Skin Tone must be selected.\nPlease try again");
            alert.showAndWait();
        } else {
            FXMLLoader loader = new FXMLLoader();
            loader.setLocation(MainApplication.class.getResource("customize-view.fxml"));
            Parent customizeViewParent = loader.load();

            //Pass In GameCharacter Data
            CustomizeController customizeController = loader.getController();
            customizeController.initGameCharacterData(gameCharacter);
            System.out.println("Character data passed to customize character view");

            //Display Scene
            Stage stage = (Stage) ((Node)event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(customizeViewParent));
            stage.setResizable(false);
            stage.show();
            System.out.println("Customize Character View Loaded");



        }


    }

    @FXML
    void SkinColor1ButtonAction(ActionEvent event) {
        gameCharacter.setSkinTone(1);
        SkinToneStatus.setText("Skin Tone 1 Selected");
    }

    @FXML
    void SkinColor2ButtonAction(ActionEvent event) {
        gameCharacter.setSkinTone(2);
        SkinToneStatus.setText("Skin Tone 2 Selected");
    }

    @FXML
    void SkinColor3ButtonAction(ActionEvent event) {
        gameCharacter.setSkinTone(3);
        SkinToneStatus.setText("Skin Tone 3 Selected");
    }

    @FXML
    void SkinColor4ButtonAction(ActionEvent event) {
        gameCharacter.setSkinTone(4);
        SkinToneStatus.setText("Skin Tone 4 Selected");
    }

    @FXML
    void SkinColor5ButtonAction(ActionEvent event) {
        gameCharacter.setSkinTone(5);
        SkinToneStatus.setText("Skin Tone 5 Selected");
    }

    @FXML
    void SkinColor6ButtonAction(ActionEvent event) {
        gameCharacter.setSkinTone(6);
        SkinToneStatus.setText("Skin Tone 6 Selected");
    }

}

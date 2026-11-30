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
import javafx.scene.control.TextField;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.io.IOException;

public class NameController {

    private GameCharacter gameCharacter = new GameCharacter();

    @FXML
    private Button NextButton;

    @FXML
    private TextField characterNameField;

    @FXML
    void NextButtonAction(ActionEvent event) throws IOException {
        String name = characterNameField.getText();
        if (name == null || name.trim().isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Input Error");
            alert.setHeaderText(null);
            alert.setContentText("Character name cannot be empty.\nPlease try again.");
            alert.showAndWait();
        } else {
            //Update GameCharacter Object
            gameCharacter.setName(name);
            System.out.println("Character name is: " + gameCharacter.getName());

            //Build Next Scene
            FXMLLoader loader = new FXMLLoader();
            loader.setLocation(MainApplication.class.getResource("skin-tone-view.fxml"));
            Parent eventViewParent = loader.load();

            //Pass In GameCharacter Data
            SkinController skinController = loader.getController();
            skinController.initGameCharacterData(gameCharacter);
            System.out.println("Character data passed to skin tone view");

            //Display Scene
            Stage stage = (Stage) ((Node)event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(eventViewParent));
            stage.setResizable(false);
            stage.show();
            System.out.println("Skin Tone View Loaded");

        }
    }
}

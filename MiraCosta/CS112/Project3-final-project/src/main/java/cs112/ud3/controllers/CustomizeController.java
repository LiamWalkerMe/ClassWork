package cs112.ud3.controllers;

import cs112.ud3.MainApplication;
import cs112.ud3.character.GameCharacter;
import cs112.ud3.character.Pet;
import cs112.ud3.character.Weapon;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyEvent;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class CustomizeController {

    @FXML
    private ImageView SkinToneImage;

    @FXML
    private ImageView ShirtStyleImage;

    @FXML
    private ImageView PantStyleImage;

    @FXML
    private ImageView PetStyleImage;

    @FXML
    private ImageView WeaponStyleImage;


    @FXML
    private ImageView HairStyleImage;

    private GameCharacter gameCharacter;
    protected void initGameCharacterData(GameCharacter gameCharacter) {
        this.gameCharacter = gameCharacter;

        Image skinToneImage = new Image(getClass().getResource("/images/skintones/SkinTone" + gameCharacter.getSkinTone() + ".png").toString());
        SkinToneImage.setImage(skinToneImage);


    }



    @FXML
    void DoneButtonAction(ActionEvent event) throws IOException {
        FXMLLoader loader = new FXMLLoader();
        loader.setLocation(MainApplication.class.getResource("final-view.fxml"));
        Parent finalViewParent = loader.load();

        //Pass In GameCharacter Data
        FinalController finalController = loader.getController();
        finalController.initGameCharacterData(gameCharacter);
        System.out.println("Character data passed to final view");

        Scene scene = new Scene(finalViewParent);
        scene.setOnKeyPressed(new EventHandler<KeyEvent>() {
            @Override
            public void handle(KeyEvent event) {
                switch(event.getCode()) {
                    case W:
                        finalController.moveBack();
                        break;
                    case A:
                        finalController.moveLeft();
                        break;
                    case S:
                        finalController.moveForward();
                        break;
                    case D:
                        finalController.moveRight();
                        break;
                    default:
                        break;
                }
            }
        });

        Stage stage = (Stage) ((Node)event.getSource()).getScene().getWindow();
        stage.setScene(scene);
        stage.setResizable(false);
        stage.show();
        System.out.println("Final View Loaded");


    }

    // HAIR COLOR //
    @FXML
    void HairColor1ButtonAction(ActionEvent event) {

        Image newImage = new Image(getClass().getResource("/images/hairstyle/HairStyle1.png").toString());
        gameCharacter.setHairStyle(1);
        HairStyleImage.setImage(newImage);
    }
    @FXML
    void HairColor2ButtonAction(ActionEvent event) {
        Image newImage = new Image(getClass().getResource("/images/hairstyle/HairStyle2.png").toString());
        gameCharacter.setHairStyle(2);
        HairStyleImage.setImage(newImage);
    }
    @FXML
    void HairColor3ButtonAction(ActionEvent event) {
        Image newImage = new Image(getClass().getResource("/images/hairstyle/HairStyle3.png").toString());
        gameCharacter.setHairStyle(3);
        HairStyleImage.setImage(newImage);
    }
    @FXML
    void HairColor4ButtonAction(ActionEvent event) {
        Image newImage = new Image(getClass().getResource("/images/hairstyle/HairStyle4.png").toString());
        gameCharacter.setHairStyle(4);
        HairStyleImage.setImage(newImage);
    }
    @FXML
    void HairColor5ButtonAction(ActionEvent event) {
        Image newImage = new Image(getClass().getResource("/images/hairstyle/HairStyle5.png").toString());
        gameCharacter.setHairStyle(5);
        HairStyleImage.setImage(newImage);
    }
    @FXML
    void HairColor6ButtonAction(ActionEvent event) {
        Image newImage = new Image(getClass().getResource("/images/hairstyle/HairStyle6.png").toString());
        gameCharacter.setHairStyle(6);
        HairStyleImage.setImage(newImage);
    }

    // SHIRT COLOR //
    @FXML
    void ShirtColor1ButtonAction(ActionEvent event) {
        Image newImage = new Image(getClass().getResource("/images/shirts/ShirtStyle1.png").toString());
        gameCharacter.setShirtColor(1);
        ShirtStyleImage.setImage(newImage);
    }
    @FXML
    void ShirtColor2ButtonAction(ActionEvent event) {
        Image newImage = new Image(getClass().getResource("/images/shirts/ShirtStyle2.png").toString());
        gameCharacter.setShirtColor(2);
        ShirtStyleImage.setImage(newImage);
    }
    @FXML
    void ShirtColor3ButtonAction(ActionEvent event) {
        Image newImage = new Image(getClass().getResource("/images/shirts/ShirtStyle3.png").toString());
        gameCharacter.setShirtColor(3);
        ShirtStyleImage.setImage(newImage);
    }
    @FXML
    void ShirtColor4ButtonAction(ActionEvent event) {
        Image newImage = new Image(getClass().getResource("/images/shirts/ShirtStyle4.png").toString());
        gameCharacter.setShirtColor(4);
        ShirtStyleImage.setImage(newImage);
    }
    @FXML
    void ShirtColor5ButtonAction(ActionEvent event) {
        Image newImage = new Image(getClass().getResource("/images/shirts/ShirtStyle5.png").toString());
        gameCharacter.setShirtColor(5);
        ShirtStyleImage.setImage(newImage);
    }
    @FXML
    void ShirtColor6ButtonAction(ActionEvent event) {
        Image newImage = new Image(getClass().getResource("/images/shirts/ShirtStyle6.png").toString());
        gameCharacter.setShirtColor(6);
        ShirtStyleImage.setImage(newImage);
    }


    // PANT COLOR //
    @FXML
    void PantColor1ButtonAction(ActionEvent event) {
        Image newImage = new Image(getClass().getResource("/images/pants/PantStyle1.png").toString());
        gameCharacter.setPantColor(1);
        PantStyleImage.setImage(newImage);
    }

    @FXML
    void PantColor2ButtonAction(ActionEvent event) {
        Image newImage = new Image(getClass().getResource("/images/pants/PantStyle2.png").toString());
        gameCharacter.setPantColor(2);
        PantStyleImage.setImage(newImage);
    }

    @FXML
    void PantColor3ButtonAction(ActionEvent event) {
        Image newImage = new Image(getClass().getResource("/images/pants/PantStyle3.png").toString());
        gameCharacter.setPantColor(3);
        PantStyleImage.setImage(newImage);
    }

    @FXML
    void PantColor4ButtonAction(ActionEvent event) {
        Image newImage = new Image(getClass().getResource("/images/pants/PantStyle4.png").toString());
        gameCharacter.setPantColor(4);
        PantStyleImage.setImage(newImage);
    }

    @FXML
    void PantColor5ButtonAciton(ActionEvent event) {
        Image newImage = new Image(getClass().getResource("/images/pants/PantStyle5.png").toString());
        gameCharacter.setPantColor(5);
        PantStyleImage.setImage(newImage);
    }

    @FXML
    void PantColor6ButtonAciton(ActionEvent event) {
        Image newImage = new Image(getClass().getResource("/images/pants/PantStyle6.png").toString());
        gameCharacter.setPantColor(6);
        PantStyleImage.setImage(newImage);
    }


    // PET SELECTION //
    @FXML
    void Pet1ButtonAction(ActionEvent event) {
        Pet pet = new Pet(gameCharacter.getName() + "'s Pet", 1);
        gameCharacter.setPet(pet);

        Image newImage = new Image(getClass().getResource("/images/pets/PetStyle1.png").toString());
        PetStyleImage.setImage(newImage);

    }
    @FXML
    void Pet2ButtonAction(ActionEvent event) {
        Pet pet = new Pet(gameCharacter.getName() + "'s Pet", 2);
        gameCharacter.setPet(pet);

        Image newImage = new Image(getClass().getResource("/images/pets/PetStyle2.png").toString());
        PetStyleImage.setImage(newImage);
    }
    @FXML
    void Pet3ButtonAction(ActionEvent event) {
        Pet pet = new Pet(gameCharacter.getName() + "'s Pet", 3);
        gameCharacter.setPet(pet);

        Image newImage = new Image(getClass().getResource("/images/pets/PetStyle3.png").toString());
        PetStyleImage.setImage(newImage);
    }

    // WEAPON SELECTION //
    @FXML
    void Weapon1ButtonAction(ActionEvent event) {
        Weapon weapon = new Weapon(gameCharacter.getName() + "'s Sword", 1);
        gameCharacter.setWeapon(weapon);

        Image newImage = new Image(getClass().getResource("/images/weapons/WeaponStyle1.png").toString());
        WeaponStyleImage.setImage(newImage);
    }

    @FXML
    void Weapon2ButtonAction(ActionEvent event) {
        Weapon weapon = new Weapon(gameCharacter.getName() + "'s Bow", 2);
        gameCharacter.setWeapon(weapon);

        Image newImage = new Image(getClass().getResource("/images/weapons/WeaponStyle2.png").toString());
        WeaponStyleImage.setImage(newImage);
    }





}

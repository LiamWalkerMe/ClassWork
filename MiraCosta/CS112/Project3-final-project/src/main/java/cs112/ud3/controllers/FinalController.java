package cs112.ud3.controllers;

import cs112.ud3.MainApplication;
import cs112.ud3.character.GameCharacter;
import javafx.animation.TranslateTransition;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class FinalController {

    @FXML
    private AnchorPane CharacterImageCollection;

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
    private int movementSpeed = 100;
    private int movementDistance = 15;

    private GameCharacter gameCharacter;

    protected void initGameCharacterData(GameCharacter gameCharacter) {
        this.gameCharacter = gameCharacter;
        System.out.println("/images/shirts/ShirtStyle" + gameCharacter.getShirtColor() + ".png");

        Image skinToneImage = new Image(getClass().getResource("/images/skintones/SkinTone" + gameCharacter.getSkinTone() + ".png").toString());
        SkinToneImage.setImage(skinToneImage);

        Image hairStyleImage = new Image(getClass().getResource("/images/hairstyle/HairStyle" + gameCharacter.getHairStyle() + ".png").toString());
        HairStyleImage.setImage(hairStyleImage);

        Image shirtStyleImage = new Image(getClass().getResource("/images/shirts/ShirtStyle" + gameCharacter.getShirtColor() + ".png").toString());
        ShirtStyleImage.setImage(shirtStyleImage);

        Image pantStyleImage = new Image(getClass().getResource("/images/pants/PantStyle" + gameCharacter.getPantColor() + ".png").toString());
        PantStyleImage.setImage(pantStyleImage);

        Image petStyleImage = new Image(getClass().getResource("/images/pets/PetStyle" + gameCharacter.getPet().getStyle() + ".png").toString());
        PetStyleImage.setImage(petStyleImage);

        Image weaponStyleImage = new Image(getClass().getResource("/images/weapons/WeaponStyle" + gameCharacter.getWeapon().getStyle() + ".png").toString());
        WeaponStyleImage.setImage(weaponStyleImage);


        System.out.println(gameCharacter);


    }

    public void quitButtonAction() {
        System.exit(0);
    }

    public void moveLeft() {
        TranslateTransition translate = new TranslateTransition();

        if(translate.getByX() > -600) {
            translate.setNode(CharacterImageCollection);
            translate.setDuration(Duration.millis(movementSpeed));
            translate.setByX(-movementDistance);
            translate.play();
        }
        System.out.println("Move Left X Position: " + translate.getFromX());

    }
    public void moveRight() {
        TranslateTransition translate = new TranslateTransition();
        if(translate.getByX() < 600) {
            translate.setNode(CharacterImageCollection);
            translate.setDuration(Duration.millis(movementSpeed));
            translate.setByX(movementDistance);
            translate.play();
        }
        System.out.println("Move Right X Position: " + translate.getToX());
    }

    public void moveBack() {
        TranslateTransition translate = new TranslateTransition();
        if(translate.getByY() > -400) {

            translate.setNode(CharacterImageCollection);
            translate.setDuration(Duration.millis(movementSpeed));
            translate.setByY(-movementDistance);
            translate.play();
            System.out.println("Move Back X Position: " + translate.getByY());
        }

    }

    public void moveForward() {
        TranslateTransition translate = new TranslateTransition();
        if(translate.getByY() < 400) {

            translate.setNode(CharacterImageCollection);
            translate.setDuration(Duration.millis(movementSpeed));
            translate.setByY(movementDistance);
            translate.play();

            System.out.println("Move Forward X Position: " + translate.getByY());
        }

    }


}
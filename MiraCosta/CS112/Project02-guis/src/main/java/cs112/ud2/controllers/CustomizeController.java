package cs112.ud2.controllers;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public class CustomizeController {

    @FXML
    private ImageView SkinToneImage;

    @FXML
    private ImageView HairStyleImage;

    @FXML
    void DoneButtonAction(ActionEvent event) {
        System.out.println("DoneButtonAction called");
    }

    // HAIR COLOR //
    @FXML
    void HairColor1ButtonAction(ActionEvent event) {

        Image newImage = new Image(getClass().getResource("/images/hairstyle/HairStyle1.png").toString());
        HairStyleImage.setImage(newImage);
        System.out.println("HairColor1ButtonAction called");
    }
    @FXML
    void HairColor2ButtonAction(ActionEvent event) {
        Image newImage = new Image(getClass().getResource("/images/hairstyle/HairStyle2.png").toString());
        HairStyleImage.setImage(newImage);
        System.out.println("HairColor2ButtonAction called");
    }
    @FXML
    void HairColor3ButtonAction(ActionEvent event) {
        Image newImage = new Image(getClass().getResource("/images/hairstyle/HairStyle3.png").toString());
        HairStyleImage.setImage(newImage);
        System.out.println("HairColor3ButtonAction called");
    }
    @FXML
    void HairColor4ButtonAction(ActionEvent event) {
        Image newImage = new Image(getClass().getResource("/images/hairstyle/HairStyle4.png").toString());
        HairStyleImage.setImage(newImage);
        System.out.println("HairColor4ButtonAction called");
    }
    @FXML
    void HairColor5ButtonAction(ActionEvent event) {
        Image newImage = new Image(getClass().getResource("/images/hairstyle/HairStyle5.png").toString());
        HairStyleImage.setImage(newImage);
        System.out.println("HairColor5ButtonAction called");
    }
    @FXML
    void HairColor6ButtonAction(ActionEvent event) {
        Image newImage = new Image(getClass().getResource("/images/hairstyle/HairStyle6.png").toString());
        HairStyleImage.setImage(newImage);
        System.out.println("HairColor6ButtonAction called");
    }

    // SHIRT COLOR //
    @FXML
    void ShirtColor1ButtonAction(ActionEvent event) {
        System.out.println("ShirtColor1ButtonAction called");
    }
    @FXML
    void ShirtColor2ButtonAction(ActionEvent event) {
        System.out.println("ShirtColor2ButtonAction called");
    }
    @FXML
    void ShirtColor3ButtonAction(ActionEvent event) {
        System.out.println("ShirtColor3ButtonAction called");
    }
    @FXML
    void ShirtColor4ButtonAction(ActionEvent event) {
        System.out.println("ShirtColor4ButtonAction called");
    }
    @FXML
    void ShirtColor5ButtonAction(ActionEvent event) {
        System.out.println("ShirtColor5ButtonAction called");
    }
    @FXML
    void ShirtColor6ButtonAction(ActionEvent event) {
        System.out.println("ShirtColor6ButtonAction called");
    }


    // PANT COLOR //
    @FXML
    void PantColor1ButtonAction(ActionEvent event) {
        System.out.println("PantColor1ButtonAction called");
    }

    @FXML
    void PantColor2ButtonAction(ActionEvent event) {
        System.out.println("PantColor2ButtonAction called");
    }

    @FXML
    void PantColor3ButtonAction(ActionEvent event) {
        System.out.println("PantColor3ButtonAction called");
    }

    @FXML
    void PantColor4ButtonAction(ActionEvent event) {
        System.out.println("PantColor4ButtonAction called");
    }

    @FXML
    void PantColor5ButtonAciton(ActionEvent event) {
        System.out.println("PantColor5ButtonAciton called");
    }


    // PET SELECTION //
    @FXML
    void Pet1ButtonAction(ActionEvent event) {
        System.out.println("Pet1ButtonAction called");
    }
    @FXML
    void Pet2ButtonAction(ActionEvent event) {
        System.out.println("Pet2ButtonAction called");
    }
    @FXML
    void Pet3ButtonAction(ActionEvent event) {
        System.out.println("Pet3ButtonAction called");
    }

    // WEAPON SELECTION //
    @FXML
    void Weapon1ButtonAction(ActionEvent event) {
        System.out.println("Weapon1ButtonAction called");
    }

    @FXML
    void Weapon2ButtonAction(ActionEvent event) {
        System.out.println("Weapon2ButtonAction called");
    }

    @FXML
    void Weapon3ButtonAction(ActionEvent event) {
        System.out.println("Weapon3ButtonAction called");
    }

    @FXML
    void Weapon4ButtonAction(ActionEvent event) {
        System.out.println("Weapon4ButtonAction called");
    }






}

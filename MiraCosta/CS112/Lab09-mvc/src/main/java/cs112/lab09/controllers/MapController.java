package cs112.lab09.controllers;

import cs112.lab09.MainApplication;
import cs112.lab09.models.Date;
import cs112.lab09.models.RevisedHistoricalEvent;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.io.IOException;


public class MapController {

    @FXML
    public void SanFranciscoButtonAction(ActionEvent event) throws IOException {
        FXMLLoader loader = new FXMLLoader();
        loader.setLocation(MainApplication.class.getResource("event-view.fxml"));
        Parent eventViewParent = loader.load();

        EventController eventController = loader.getController();
        eventController.initData("San Francisco, CA",
                new RevisedHistoricalEvent("a minor riot between Black and white soldiers occurred in the Presidio in San Francisco",
                        new Date(5,15,1919),
                        "a minor riot between Black and white soldiers occurred in the Presidio in San Francisco after a dispute about a Thai soldier who was moved from the \"colored quarters\" to the white military housing. Despite defending our country, housing for Black soldiers was not only segregated but often inferior. Black soldiers also faced increased attacks and other forms of discrimination upon returning home.",
                        "https://cdr.lib.uc.edu/downloads/1c1Bdm56n?locale=en"));

        Stage stage = new Stage();
        stage.initModality(Modality.APPLICATION_MODAL);
        stage.setScene(new Scene(eventViewParent));
        stage.setResizable(false);
        stage.show();
    }
    @FXML
    public void ArizonaButtonAction(ActionEvent event) throws IOException {
        FXMLLoader loader = new FXMLLoader();
        loader.setLocation(MainApplication.class.getResource("event-view.fxml"));
        Parent eventViewParent = loader.load();

        EventController eventController = loader.getController();
        eventController.initData("Bisbee, AZ",
                new RevisedHistoricalEvent("Local police in Bisbee, Arizona attacked the 10th U.S.\n" +
                        "Cavalry, an African-American unit known as the\n" +
                        "\"Buffalo Soldiers,\" formed in 1866.",
                        new Date(5,15,1919),
                        "Although sources are limited, the attack occurred on the eve of celebrations meant to honor returning soldiers (like in Norfolk, Virginia).",
                        "https://cdr.lib.uc.edu/downloads/1c1Bdm56n?locale=en"));

        Stage stage = new Stage();
        stage.initModality(Modality.APPLICATION_MODAL);
        stage.setScene(new Scene(eventViewParent));
        stage.setResizable(false);
        stage.show();
    }


}

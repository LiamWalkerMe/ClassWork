package cs112.lab08;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import java.util.Random;

public class MainController {
    @FXML
    private Label welcomeText;

    @FXML
    private ImageView cardImage;

    @FXML
    private  Label currentCardLabel;

    @FXML
    private Button randomCardButton;

    @FXML
    private ProgressBar progressBar;

    private static final LoteriaCard[] LOTERIA_CARDS = {
            new LoteriaCard("Las matematicas", "1.png", 1),
            new LoteriaCard("Las ciencias", "2.png", 2),
            new LoteriaCard("La Tecnología", "8.png", 8),
            new LoteriaCard("La ingeniería", "9.png", 9),
    };

    private boolean[] drawn = new boolean[LOTERIA_CARDS.length];
    private int drawnCount = 1;
    private int currentCardIndex = 0;


    public void randomCardButtonAction() {
        Random rand = new Random();
        int index;

        if(drawnCount > 4) {
            Image finalImage = new Image(getClass().getResource("/images/0.png").toString());
            cardImage.setImage(finalImage);

            progressBar.setStyle("-fx-accent: red;");
            progressBar.setProgress(1);

            currentCardLabel.setWrapText(true);
            currentCardLabel.setText("GAME OVER. No more cards!");

            randomCardButton.setDisable(true);


        } else {
            do {
                index = rand.nextInt(LOTERIA_CARDS.length);
            } while (drawn[index]); {
                drawn[index] = true;
                currentCardLabel.setText(LOTERIA_CARDS[index].getCardName());
                Image card = new Image(getClass().getResource("/images/" + LOTERIA_CARDS[index].getImageName()).toString());
                cardImage.setImage(card);
                progressBar.setProgress((double) drawnCount/4);
            }
            drawnCount++;
        }
    }


}
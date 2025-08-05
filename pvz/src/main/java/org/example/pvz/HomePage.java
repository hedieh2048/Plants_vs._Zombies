package org.example.pvz;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonBar;
import model.player.Player;

import java.net.URL;
import java.util.ResourceBundle;

public class HomePage implements Initializable {

    @FXML
    private Button backBtn;

    @FXML
    private ButtonBar buttonBar;

    @FXML
    private Button nightBtn;

    private static Player player;

    public static void setPlayer(Player player) {
        HomePage.player = player;
    }

    public static Player getPlayer() {
        return player;
    }

    @FXML
    void goBack(ActionEvent event) {

    }

    @FXML
    void goNight(ActionEvent event) {

    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        for(int i=0 ; i<buttonBar.getButtons().size() ; i++){
            if(i < player.getCurrentLevel()){
                Button button = (Button) buttonBar.getButtons().get(i);
                button.setStyle("-fx-background-color : green");
                int level = i+1;
                button.setOnAction(actionEvent -> {
                    new GameView(level , player).start(HelloApplication.getStage());
                });
            }
        }
    }
}

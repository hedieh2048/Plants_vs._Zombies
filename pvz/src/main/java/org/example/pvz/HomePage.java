package org.example.pvz;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonBar;
import model.player.Player;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class HomePage implements Initializable {

    @FXML
    private Button backBtn;

    @FXML
    private ButtonBar buttonBar;

    @FXML
    private Button nightBtn;

    @FXML
    private Button ScoreboardBtn;

    @FXML
    private Button settingBtn;

    private static Player player;

    public static void setPlayer(Player player) {
        HomePage.player = player;
    }

    public static Player getPlayer() {
        return player;
    }

    @FXML
    void goBack(ActionEvent event) {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("start.fxml"));
        try {
            Scene scene = new Scene(fxmlLoader.load());
            HelloApplication.getStage().setScene(scene);

        } catch (IOException ex) {
            throw new RuntimeException(ex);

        }
    }

    @FXML
    void goNight(ActionEvent event) {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("home_page_night.fxml"));
        try {
            Scene scene = new Scene(fxmlLoader.load());
            HelloApplication.getStage().setScene(scene);

        } catch (IOException ex) {
            throw new RuntimeException(ex);

        }
    }
    @FXML
    void goScoreboard(ActionEvent event) {
        new ScoreboardPage(player).start(HelloApplication.getStage());

    }

    @FXML
    void goSetting(ActionEvent event) {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("settings.fxml"));
        try {
            Scene scene = new Scene(fxmlLoader.load());
            HelloApplication.getStage().setScene(scene);

        } catch (IOException ex) {
            throw new RuntimeException(ex);

        }
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        for(int i=0 ; i<buttonBar.getButtons().size() ; i++){
            if(i < player.getCurrentLevel()){
                Button button = (Button) buttonBar.getButtons().get(i);
                button.setStyle("-fx-background-color : lightgreen");
                int level = i+1;
                button.setOnAction(actionEvent -> {
                    new GameView(level).start(HelloApplication.getStage());
                });
            }
        }
    }
}

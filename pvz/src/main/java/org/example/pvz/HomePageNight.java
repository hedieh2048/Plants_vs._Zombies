package org.example.pvz;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonBar;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class HomePageNight implements Initializable {

    @FXML
    private Button ScoreboardBtn;

    @FXML
    private Button backBtn;

    @FXML
    private ButtonBar buttonBar;

    @FXML
    private Button dayBtn;

    @FXML
    private Button settingBtn;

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
    void goDay(ActionEvent event) {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("home_page.fxml"));
        try {
            Scene scene = new Scene(fxmlLoader.load());
            HelloApplication.getStage().setScene(scene);

        } catch (IOException ex) {
            throw new RuntimeException(ex);

        }
    }

    @FXML
    void goScoreboard(ActionEvent event) {
        new ScoreboardPage(HomePage.getPlayer()).start(HelloApplication.getStage());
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
            int level = i+4;
            if(level <= HomePage.getPlayer().getCurrentLevel()){
                Button button = (Button) buttonBar.getButtons().get(i);
                button.setStyle("-fx-background-color : green");
                button.setOnAction(actionEvent -> {
                    new GameView(level).start(HelloApplication.getStage());
                });
            }
        }
    }
}

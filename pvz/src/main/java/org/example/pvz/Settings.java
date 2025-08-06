package org.example.pvz;

import controller.playerController.PlayerController;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.TextField;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class Settings implements Initializable {

    @FXML
    private TextField passwordField;

    @FXML
    private ChoiceBox<String> soundChoiceBox;

    @FXML
    private Button submitBtn;

    @FXML
    private TextField usernameField;

    @FXML
    void goNext(ActionEvent event) {
        passwordField.requestFocus();
    }

    @FXML
    void submit(ActionEvent event) {
        PlayerController.getPlayerController().getCurrentPlayer().setPassword(passwordField.getText());
        PlayerController.getPlayerController().getCurrentPlayer().setUsername(usernameField.getText());
        PlayerController.getPlayerController().saveProgress();
        if(soundChoiceBox.getValue().equals("On"))
            HelloApplication.getMediaPlayer().play();
        else
            HelloApplication.getMediaPlayer().pause();

        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("home_page.fxml"));
        try {
            Scene scene = new Scene(fxmlLoader.load());
            HelloApplication.getStage().setScene(scene);
        } catch (IOException ex) {
            throw new RuntimeException(ex);
        }

    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        passwordField.setText(HomePage.getPlayer().getPassword());
        usernameField.setText(HomePage.getPlayer().getUsername());
        soundChoiceBox.getItems().addAll("On" , "Off");
    }
}

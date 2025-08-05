package org.example.pvz;

import controller.playerController.PlayerController;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.TextField;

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
        //PlayerController.getPlayerController().saveProgress();
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        passwordField.setText(HomePage.getPlayer().getPassword());
        usernameField.setText(HomePage.getPlayer().getUsername());
        soundChoiceBox.getItems().addAll("On" , "Off");
    }
}

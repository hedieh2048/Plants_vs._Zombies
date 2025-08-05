package org.example.pvz;

import controller.playerController.PlayerController;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

import java.io.IOException;

public class SignUpPage {

    @FXML
    private Label messageLabel;

    @FXML
    private PasswordField passwordField;

    @FXML
    private Button signUpBtn;

    @FXML
    private TextField usernameField;

    private final PlayerController controller = PlayerController.getPlayerController();

    @FXML
    void goNext(ActionEvent event) {
        passwordField.requestFocus();
    }

    @FXML
    void signUp(ActionEvent event) {
        if(controller.signup(usernameField.getText() , passwordField.getText())){
            HomePage.setPlayer(controller.getCurrentPlayer());
            FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("home_page.fxml"));
            try {
                Scene scene = new Scene(fxmlLoader.load());
                HelloApplication.getStage().setScene(scene);


            } catch (IOException ex) {
                throw new RuntimeException(ex);

            }
        }
        else
            messageLabel.setText("You already have an account");
    }

}



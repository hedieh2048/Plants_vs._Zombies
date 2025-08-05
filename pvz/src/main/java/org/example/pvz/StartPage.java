package org.example.pvz;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.input.MouseEvent;

import java.io.IOException;

public class StartPage {

    @FXML
    private Label exitBtn;

    @FXML
    private Label loginBtn;

    @FXML
    private Label signUpBtn;

    @FXML
    void exit(MouseEvent event) {
        System.exit(0);
    }

    @FXML
    void login(MouseEvent event) {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("login_page.fxml"));
        try {
            Scene scene = new Scene(fxmlLoader.load());
            HelloApplication.getStage().setScene(scene);
        } catch (IOException ex) {
            throw new RuntimeException(ex);

        }
    }

    @FXML
    void signup(MouseEvent event) {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("signup_page.fxml"));
        try {
            Scene scene = new Scene(fxmlLoader.load());
            HelloApplication.getStage().setScene(scene);
        } catch (IOException ex) {
            throw new RuntimeException(ex);

        }
    }

}

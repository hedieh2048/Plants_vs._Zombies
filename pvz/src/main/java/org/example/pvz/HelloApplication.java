package org.example.pvz;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.stage.Stage;

import java.io.File;
import java.io.IOException;

public class HelloApplication extends Application {
    private static Stage stage;
    private static MediaPlayer mediaPlayer;

    public static Stage getStage() {
        return stage;
    }

    public static MediaPlayer getMediaPlayer() {
        return mediaPlayer;
    }

    @Override
    public void start(Stage stage) throws IOException {
        HelloApplication.stage = stage;
        String path = new File("src/main/resources/org/example/pvz/Grasswalk.mp3").toURI().toString();
        mediaPlayer = new MediaPlayer(new Media(path));
        mediaPlayer.setCycleCount(MediaPlayer.INDEFINITE);
        mediaPlayer.setVolume(0.5);
        mediaPlayer.play();
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("start.fxml"));
        Scene scene = new Scene(fxmlLoader.load() );
        stage.setTitle("Plants Vs. Zombies");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}
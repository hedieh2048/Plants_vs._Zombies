package org.example.pvz;

import controller.playerController.DatabaseManager;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import model.player.Player;

import java.io.IOException;
import java.util.List;

public class ScoreboardPage extends Application {

    private final DatabaseManager database = new DatabaseManager();
    private final Player currentPlayer;

    public ScoreboardPage(Player currentPlayer) {
        this.currentPlayer = currentPlayer;
    }

    @Override
    public void start(Stage primaryStage) {
        BorderPane root = new BorderPane();
        root.setStyle("-fx-padding: 20");


        Label title = new Label("Score Board");
        title.setStyle("-fx-font-size: 22px; -fx-font-weight: bold;");
        BorderPane.setAlignment(title, javafx.geometry.Pos.CENTER);
        root.setTop(title);

        GridPane grid = new GridPane();
        grid.setPadding(new Insets(10));
        grid.setStyle("-fx-grid-lines-visible: true;");


        String[] headers = {"ID", "Username", "Password", "Level", "Wins", "Losses", "Unlocked Plants"};
        for (int col = 0; col < headers.length; col++) {
            Label headerLabel = new Label(headers[col]);
            headerLabel.setStyle("-fx-font-weight: bold; -fx-underline: true;");
            grid.add(headerLabel, col, 0);
        }

        List<Player> players = database.getAllPlayersSorted();
        for (int i = 0; i < players.size(); i++) {
            Player player = players.get(i);
            int row = i + 1;

            String[] values = {
                    String.valueOf(player.getId()),
                    player.getUsername(),
                    player.getPassword(),
                    String.valueOf(player.getCurrentLevel()),
                    String.valueOf(player.getWins()),
                    String.valueOf(player.getLosses()),
                    String.join(" , ", player.getUnlockedPlants())
            };

            for (int col = 0; col < values.length; col++) {
                Label cell = new Label(values[col]);
                if (player.getUsername().equals(currentPlayer.getUsername())) {
                    cell.setTextFill(Color.GREEN);
                    cell.setStyle("-fx-font-weight: bold; ");
                }
                grid.add(cell, col, row);
            }
        }

        ScrollPane scrollPane = new ScrollPane(grid);
        scrollPane.setFitToWidth(true);
        root.setCenter(scrollPane);

        Button backButton = new Button("Back");
        backButton.setStyle("-fx-font-size: 16px; -fx-padding: 5 20;");
        backButton.setOnAction(e -> {
            FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("home_page.fxml"));
            try {
                Scene scene = new Scene(fxmlLoader.load());
                HelloApplication.getStage().setScene(scene);

            } catch (IOException ex) {
                throw new RuntimeException(ex);

            }
        });

        HBox bottomBox = new HBox(backButton);
        bottomBox.setAlignment(javafx.geometry.Pos.CENTER_LEFT);
        bottomBox.setPadding(new Insets(10, 0, 0, 10));
        root.setBottom(bottomBox);

        Scene scene = new Scene(root, 800, 400);
        primaryStage.setScene(scene);
        primaryStage.show();
    }
}

package org.example.pvz;

import controller.gameController.*;
import controller.playerController.PlayerController;
import javafx.animation.TranslateTransition;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.*;
import javafx.scene.layout.*;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import javafx.util.Duration;
import model.plants.*;
import model.player.Player;
import model.zombies.*;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;


public class GameView extends Application {

    private final int CELL_HEIGHT = 105;
    private final int CELL_WIDTH=87;
    private final int ROWS = 5;
    private final int COLS = 9;

    private final GameController controller ;
    private final StackPane[][] gridCells = new StackPane[ROWS][COLS];

    private final Map<Zombie, ImageView> zombieViews = new HashMap<>();
    private final Map<Plant, ImageView> plantViews = new HashMap<>();
    private final Map<Bullet, ImageView> bulletViews = new HashMap<>();

    private GridPane gridPane;
    private Label sunLabel;
    private HBox top;

    private int level=3;

    private PlantType selectedPlant ;

    private final BorderPane root = new BorderPane();

    public GameView(int level){
        this.level=level;
        controller = new GameController(this , level);
    }


    @Override
    public void start(Stage primaryStage) {
        controller.setView(this);
        createTopBar();
        root.getChildren().add(createGameGrid());
        gridPane.setLayoutY(120);
        gridPane.setLayoutX(270);

        Image bgImage;
        if(level<=3)bgImage = new Image(getClass().getResource("/org/example/pvz/Frontyard.jpg").toExternalForm());
        else bgImage= new Image(getClass().getResource("/org/example/pvz/FrontyardNight.jpg").toExternalForm());
        ImageView imageView = new ImageView(bgImage);
        imageView.setFitWidth(1500);
        imageView.setFitHeight(650);
        imageView.setLayoutY((720 - imageView.getFitHeight()) / 2);

        root.getChildren().add(imageView);
        imageView.toBack();

        createBackBtn();

        Scene scene = new Scene(root, 800, 600);
        primaryStage.setScene(scene);
        primaryStage.setTitle("Plants vs Zombies");
        primaryStage.setFullScreen(true);
        primaryStage.show();

        ZombieSpawnerThread spawnerThread = new ZombieSpawnerThread(controller);
        controller.setZombieSpawnerThread(spawnerThread);
        spawnerThread.start();

        if(level <= 3) {
            SunProducerThread sunProducerThread = new SunProducerThread(controller);
            controller.setSunProducerThread(sunProducerThread);
            sunProducerThread.start();
        }

        int waves = (level <= 3) ? level : level-3;
        GameTimerThread timerThread = new GameTimerThread(controller , waves);
        controller.setGameTimerThread(timerThread);
        timerThread.start();


    }

    private void createTopBar() {
        top = new HBox();
        top.setAlignment(Pos.BOTTOM_LEFT);
        top.setPrefHeight(78);
        ImageView imageView = new ImageView(new Image(getClass().getResource("/org/example/pvz/CardsBoard.jpg").toExternalForm()));
        root.getChildren().add(imageView);
        root.setTop(top);
        sunLabel = new Label(Integer.toString(controller.getSun()));
        sunLabel.setStyle("-fx-font-size: 12px; -fx-text-fill: black; -fx-padding: 30px 27px 0px 27px; -fx-font-weight: bold; ");
        top.getChildren().add(sunLabel);

        for(String plantName : PlayerController.getPlayerController().getCurrentPlayer().getUnlockedPlants()){
            PlantType plantType = PlantType.valueOf(plantName);
            if(level>3 || !plantType.isNightSpecial())
                addCard(plantType);
        }

    }
    private void createBackBtn(){
        Button backButton = new Button("Back");
        backButton.setTextFill(Color.GREEN);
        backButton.setStyle("-fx-font-size: 16px; -fx-padding: 5 20; -fx-background-color: lightgray");
        backButton.setOnAction(e -> {
            controller.stopGame();
            FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("home_page.fxml"));
            try {
                Scene scene = new Scene(fxmlLoader.load());
                HelloApplication.getStage().setScene(scene);

            } catch (IOException ex) {
                throw new RuntimeException(ex);

            }
        });
        root.setBottom(backButton);
    }
    private void addCard(PlantType type){
        ImageView imageView = new ImageView(new Image(getClass().getResource("/org/example/pvz/" + type.getName() +"Card.jpg").toExternalForm()));
        imageView.setOnMouseClicked(event ->{
            selectedPlant = type;
        });
        top.getChildren().add(imageView);
    }

    private GridPane createGameGrid() {
        gridPane = new GridPane();

        for (int row = 0; row < ROWS; row++) {
            for (int col = 0; col < COLS; col++) {
                StackPane cell = new StackPane();
                cell.setMaxSize(CELL_WIDTH, CELL_HEIGHT);
                cell.setMinSize(CELL_WIDTH, CELL_HEIGHT);

                int r = row, c = col;
                cell.setOnMouseClicked(e -> onCellClicked(r, c));
                gridCells[row][col] = cell;
                gridPane.add(cell, col, row);
            }
        }
        return gridPane;
    }

    private void onCellClicked(int row, int col) {
        if(selectedPlant == null){
            return;
        }
        Plant plant = switch (selectedPlant.getCategory()) {
            case "Shooter" -> new ShooterPlant(selectedPlant , row , col);
            case "SunProducer" -> new SunProducerPlant(selectedPlant, row , col);
            case "Explosive" -> new ExplosivePlant(selectedPlant, row, col);
            case "Defensive" -> new DefensivePlant(selectedPlant, row, col);
            default -> null;
        };
        if (plant != null && controller.plant(plant, row, col)) {
            Image image = new Image(getClass().getResource("/org/example/pvz/" + plant.getName() + ".gif").toExternalForm());
            plantViews.put(plant , new ImageView(image));
            updateCell(row, col, plant);
            selectedPlant = null;
        }
    }

    public void updateCell(int row, int col, Plant plant) {
        Platform.runLater(() -> {
            ImageView image = plantViews.get(plant);
            if(image == null) {
                image = new ImageView(new Image(getClass().getResource("/org/example/pvz/" + plant.getName() + ".gif").toExternalForm()));
                plantViews.put(plant , image);

            }
            StackPane cell = gridCells[row][col];
            cell.getChildren().clear();
            cell.getChildren().add(image);
            sunLabel.setText(Integer.toString(controller.getSun()));
        });
    }
    public void clearCell(int row , int col){
        Platform.runLater(() -> {
            StackPane cell = gridCells[row][col];
            cell.getChildren().clear();
        });
    }
    public void setScared(boolean scared , ShooterPlant plant){
        Platform.runLater(() -> {
            ImageView imageView = plantViews.get(plant);
            if (scared)
                imageView.setImage(new Image(getClass().getResource("/org/example/pvz/" + plant.getName() + "Cry.gif").toExternalForm()));
            else
                imageView.setImage(new Image(getClass().getResource("/org/example/pvz/" + plant.getName() + ".gif").toExternalForm()));
        });
    }
    public void moveZombie(Zombie zombie , int interval) {
        Platform.runLater(() -> {
            ImageView img = zombieViews.get(zombie);
            if (img == null) return;
            img.setImage(new Image(getClass().getResource("/org/example/pvz/" + zombie.getName() + ".gif").toExternalForm()));
            TranslateTransition tt = new TranslateTransition(Duration.millis(interval), img);
            tt.setByX(-CELL_WIDTH);
            tt.play();
        });
    }

    public void attackZombie(Zombie zombie){
        Platform.runLater(() -> {
            zombieViews.get(zombie).setImage(new Image(getClass().getResource("/org/example/pvz/" + zombie.getName() + "Attack.gif").toExternalForm()));
        });
    }
    public void createZombie(Zombie zombie) {
        Platform.runLater(() -> {
            Image image = new Image(getClass().getResource("/org/example/pvz/" + zombie.getName() + ".gif").toExternalForm());
            ImageView imageView = new ImageView(image);
            imageView.setLayoutY(60 + zombie.getRow() * CELL_HEIGHT);
            imageView.setLayoutX(900);
            root.getChildren().add(imageView);
            zombieViews.put(zombie, imageView);
        });
    }
    public void changeZombie(Zombie zombie){
        Platform.runLater(() -> {
            ImageView imageView = zombieViews.remove(zombie);
            Image image = new Image(getClass().getResource("/org/example/pvz/" + zombie.getBackUp().getName() + ".gif").toExternalForm());
            imageView.setImage(image);
            zombieViews.put(zombie.getBackUp(), imageView);
        });
    }
    public void removeZombie(ImageView imageView){
        Platform.runLater(() -> {
            TranslateTransition tt = new TranslateTransition(Duration.seconds(3) , imageView);
            tt.setByX(0);
            tt.play();
            tt.setOnFinished(event -> {
                root.getChildren().remove(imageView);
            });
        });
    }
    public void explodeZombie(Zombie zombie){
        Platform.runLater(() -> {
            ImageView imageView = zombieViews.remove(zombie);
            imageView.setImage(new Image(getClass().getResource("/org/example/pvz/BoomDie.gif").toExternalForm()));
            removeZombie(imageView);
        });
    }
    public void dieZombie(Zombie zombie){
        Platform.runLater(() -> {
            ImageView imageView = zombieViews.remove(zombie);
            if (zombie.getName().equals("LostNewspaperZombie"))
                imageView.setImage(new Image(getClass().getResource("/org/example/pvz/Die.gif").toExternalForm()));
            else
                imageView.setImage(new Image(getClass().getResource("/org/example/pvz/ZombieDie.gif").toExternalForm()));
            removeZombie(imageView);
        });
    }
    public void createBullet(Bullet bullet){
        Platform.runLater(() -> {
            Image image = new Image(getClass().getResource("/org/example/pvz/" + bullet.getShooter().getBulletType() + ".jpg").toExternalForm());
            ImageView imageView = new ImageView(image);
            imageView.setLayoutY(140 + bullet.getShooter().getRow() * CELL_HEIGHT);
            imageView.setLayoutX(340 + bullet.getShooter().getColumn() * CELL_WIDTH);
            root.getChildren().add(imageView);
            bulletViews.put(bullet, imageView);
        });
    }
    public void moveBullet(Bullet bullet) {
        Platform.runLater(() -> {
            ImageView img = bulletViews.get(bullet);
            if (img == null) return;
            TranslateTransition tt = new TranslateTransition(Duration.millis((100)), img);

            tt.setByX(CELL_WIDTH);
            tt.play();
        });
    }
    public void removeBullet(Bullet bullet){
        Platform.runLater(() -> {
            ImageView imageView = bulletViews.remove(bullet);
            root.getChildren().remove(imageView);
        });
    }
    public void produceSun(int row , int col , int value){
        Platform.runLater(() -> {
            ImageView imageView = new ImageView(new Image(getClass().getResource("/org/example/pvz/Sun.jpg").toExternalForm()));
            imageView.setOnMouseClicked(event -> {
                controller.addSun(value);
                sunLabel.setText(Integer.toString(controller.getSun()));
                gridCells[row][col].getChildren().remove(imageView);
            });
            gridCells[row][col].getChildren().add(imageView);
        });
    }
    public void endGame(String status){
        Platform.runLater(() -> {
            String path = new File("src/main/resources/org/example/pvz/" + status + ".mp3").toURI().toString();
            MediaPlayer mediaPlayer = new MediaPlayer(new Media(path));
            mediaPlayer.setVolume(1);
            mediaPlayer.play();
            FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("home_page.fxml"));
            try {
                Scene scene = new Scene(fxmlLoader.load());
                HelloApplication.getStage().setFullScreen(false);
                HelloApplication.getStage().setScene(scene);


            } catch (IOException ex) {
                throw new RuntimeException(ex);

            }
        });
    }

    public static void main(String[] args) {
        launch();
    }
}


package org.example.pvz;

import controller.gameController.*;
import javafx.animation.TranslateTransition;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import javafx.animation.AnimationTimer;
import javafx.util.Duration;
import model.plants.*;
import model.zombies.*;

import java.util.HashMap;
import java.util.Map;


public class GameView extends Application {

    private final int CELL_HEIGHT = 105;
    private final int CELL_WIDTH=87;
    private final int ROWS = 5;
    private final int COLS = 9;

    private final GameController controller = new GameController();
    private final StackPane[][] gridCells = new StackPane[ROWS][COLS];

    private final Map<Zombie, ImageView> zombieViews = new HashMap<>();
    private final Map<Plant, ImageView> plantViews = new HashMap<>();
    private final Map<Bullet, ImageView> bulletViews = new HashMap<>();

    private GridPane gridPane;
    private Label sunLabel;

    private PlantType selectedPlant = PlantType.PEASHOOTER;

    private BorderPane root = new BorderPane();



    @Override
    public void start(Stage primaryStage) {
        controller.setView(this);

        //root.setTop(createTopBar());
        root.getChildren().add(createGameGrid());
        gridPane.setLayoutY(120);
        gridPane.setLayoutX(270);
        //---------------------------
        Image bgImage = new Image(getClass().getResource("/org/example/pvz/Frontyard.jpg").toExternalForm());
        ImageView imageView = new ImageView(bgImage);
        imageView.setFitWidth(1500);
        imageView.setFitHeight(650);
        imageView.setLayoutY((720 - imageView.getFitHeight()) / 2);

        root.getChildren().add(imageView);
        imageView.toBack();
        //--------------------------------
        Scene scene = new Scene(root, 800, 600);
        primaryStage.setScene(scene);
        primaryStage.setTitle("Plants vs Zombies");
        primaryStage.setFullScreen(true);
        primaryStage.show();

        ZombieSpawnerThread spawnerThread = new ZombieSpawnerThread(controller);
        spawnerThread.start();


//        startGameLoop();
    }

//    private HBox createTopBar() {
//        sunLabel = new Label("Sun: " + controller.getSun());
//        Button spawnZombieBtn = new Button("Spawn Zombie");
//        spawnZombieBtn.setOnAction(e -> controller.spawnZombie(ZombieType.BASIC, (int)(Math.random() * 5)));
//
//        HBox top = new HBox(20, sunLabel, spawnZombieBtn);
//        top.setAlignment(Pos.CENTER_LEFT);
//        top.setStyle("-fx-padding: 10; -fx-background-color: #ccf;");
//        return top;
//    }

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
        });
    }
    public void clearCell(int row , int col){
        Platform.runLater(() -> {
            StackPane cell = gridCells[row][col];
            cell.getChildren().clear();
        });
    }

    public void moveZombie(Zombie zombie) {
        Platform.runLater(() -> {
            ImageView img = zombieViews.get(zombie);
            if (img == null) return;
            img.setImage(new Image(getClass().getResource("/org/example/pvz/" + zombie.getName() + ".gif").toExternalForm()));
            TranslateTransition tt = new TranslateTransition(Duration.seconds((8.0 / zombie.getSpeed())), img);

            int destX = -CELL_WIDTH;
            tt.setByX(destX);
            tt.play();
        });
    }

    public void attackZombie(Zombie zombie){
        zombieViews.get(zombie).setImage(new Image(getClass().getResource("/org/example/pvz/" + zombie.getName() + "Attack.gif").toExternalForm()));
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
//    private void startGameLoop() {
//        new AnimationTimer() {
//            @Override
//            public void handle(long now) {
//                updateView();
//            }
//        }.start();
//    }
//
//    private void updateView() {
//
//        sunLabel.setText("Sun: " + controller.getSun());
//
//
//        for (int row = 0; row < ROWS; row++) {
//            for (int col = 0; col < COLS; col++) {
//                StackPane cell = gridCells[row][col];
//                cell.getChildren().removeIf(node -> node instanceof ImageView && !"Plant".equals(node.getId()));
//            }
//        }
//
//
//        for (int row = 0; row < ROWS; row++) {
//            for (Zombie zombie : controller.getZombieRows()[row]) {
//                Image image = new Image(getClass().getResource("/org/example/pvz/" + zombie.getName() + ".gif").toExternalForm());
//                ImageView img = new ImageView(image);
//                img.setFitWidth(50);
//                img.setFitHeight(50);
//                gridCells[row][zombie.getColumn()].getChildren().add(img);
//            }
//        }
//
//
//        for (Bullet bullet : controller.getBullets()) {
//            Image image = new Image(getClass().getResource("/org/example/pvz/" + bullet.getShooter().getBulletType()  + "jpg").toExternalForm());
//            ImageView img = new ImageView(image);
//            img.setFitWidth(20);
//            img.setFitHeight(20);
//            gridCells[bullet.getShooter().getRow()][bullet.getColumn()].getChildren().add(img);
//        }
//    }

    public static void main(String[] args) {
        launch();
    }
}


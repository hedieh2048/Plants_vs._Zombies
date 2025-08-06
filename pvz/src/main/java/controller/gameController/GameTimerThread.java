package controller.gameController;

import controller.playerController.PlayerController;
import model.zombies.ZombieType;

public class GameTimerThread extends Thread {
    private final GameController controller;
    private int waveNumbers;
    private volatile boolean running = true;

    public GameTimerThread(GameController controller, int waveNumbers) {
        this.controller = controller;
        this.waveNumbers = waveNumbers;
    }

    @Override
    public void run() {

        while (running) {
            try {
                Thread.sleep(90000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            if(waveNumbers > 0){
                controller.spawnZombie(ZombieType.FLAG , 2);
                controller.getZombieSpawnerThread().setMinMilliSec(1000);
                waveNumbers--;
                try {
                    Thread.sleep(30000);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
                controller.getZombieSpawnerThread().setMinMilliSec(8000);

            }
           else {
                controller.getZombieSpawnerThread().stopSpawning();
                break;
           }
        }

        if (running) {
            checkAndEndGame();
        }
    }

    private void checkAndEndGame() {
        if (controller.allZombiesDead()) {
            PlayerController.getPlayerController().increaseWins(controller.getLevel());
            controller.getView().endGame("win");
            controller.stopGame();
        } else {

            while (!controller.allZombiesDead()) {
                try {
                    Thread.sleep(500);
                } catch (InterruptedException e) {
                    break;
                }
            }
            PlayerController.getPlayerController().increaseWins(controller.getLevel());
            controller.getView().endGame("win");
            controller.stopGame();
        }
    }

    public void stopTimer() {
        running = false;
    }
}


package controller.gameController;

import model.zombies.*;

import java.util.Random;

public class ZombieSpawnerThread extends Thread {
    private final GameController controller;
    private boolean running = true;

    public ZombieSpawnerThread(GameController controller) {
        this.controller = controller;
    }

    public void stopSpawning() {
        running = false;
    }

    @Override
    public void run() {
        Random random = new Random();

        while (running) {
            try {
                int waitTime = 3000 + random.nextInt(10000);
                Thread.sleep(waitTime);

                int row = random.nextInt(5);
                ZombieType type = ZombieType.BASIC;
                controller.spawnZombie(type, row);
            } catch (InterruptedException ignored) {}
        }
    }
}


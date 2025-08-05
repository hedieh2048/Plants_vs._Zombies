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
                int waitTime = 8000 + random.nextInt(10000);
                Thread.sleep(waitTime);

                int row = random.nextInt(5);
                int typeNumber = random.nextInt(7);
                ZombieType type;
                if(typeNumber <3) type=ZombieType.BASIC;
                else if(typeNumber <5)type=ZombieType.CONEHEAD;
                else if(typeNumber == 5)type=ZombieType.NEWSPAPER;
                else type = ZombieType.SCREENDOOR;

                controller.spawnZombie(type, row);
            } catch (InterruptedException ignored) {}
        }
    }
}


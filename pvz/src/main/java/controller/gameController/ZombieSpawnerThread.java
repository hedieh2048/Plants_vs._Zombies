package controller.gameController;

import model.zombies.*;

import java.util.Random;

public class ZombieSpawnerThread extends Thread {
    private final GameController controller;
    private boolean running = true;
    private int minMilliSec =8000;

    public ZombieSpawnerThread(GameController controller) {
        this.controller = controller;
    }

    public void stopSpawning() {
        running = false;
    }

    public void setMinMilliSec(int minMilliSec) {
        this.minMilliSec = minMilliSec;
    }

    @Override
    public void run() {
        Random random = new Random();

        while (running) {
            try {
                int waitTime = minMilliSec + random.nextInt(3000);
                Thread.sleep(waitTime);
                if(!running)break;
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


package controller.gameController;

import model.plants.*;
import model.zombies.*;

public class ZombieThread extends Thread {
    private final GameController controller;
    private Zombie zombie;
    private boolean running = true;

    public void setZombie(Zombie zombie) {
        this.zombie = zombie;
    }

    public ZombieThread(GameController controller, Zombie zombie) {
        this.controller = controller;
        this.zombie = zombie;
    }

    public synchronized void stopThread() {
        running = false;
    }

    private synchronized boolean isRunning() {
        return running;
    }

    @Override
    public void run() {
        int interval = 5000 / zombie.getSpeed();

        while (isRunning() && zombie.getColumn() >= 0) {
            controller.moveZombieStep(zombie);
            try {
                Thread.sleep(interval);
            } catch (InterruptedException ignored) {}
        }
    }
}


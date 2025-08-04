package controller.gameController;

import model.plants.*;
import model.zombies.*;

public class ShooterThread extends Thread {
    private final GameController controller;
    private final ShooterPlant plant;
    private final int row, col;
    private boolean running = true;

    public ShooterThread(GameController controller, ShooterPlant plant, int row, int col) {
        this.controller = controller;
        this.plant = plant;
        this.row = row;
        this.col = col;
    }

    public synchronized void stopThread() {
        running = false;
    }

    private synchronized boolean isRunning() {
        return running;
    }

    @Override
    public void run() {
        int delay = 2000 / plant.getFireRate();

        while (isRunning()) {
            if(controller.getZombieRows()[row].isEmpty())continue;
            if(plant.getName().equals("ScaredyShroom") && controller.checkScared(plant)){
                try {
                    Thread.sleep(delay);
                } catch (InterruptedException ignored) {}
                continue;
            }
            Bullet bullet = new Bullet(plant);
            controller.addBullet(bullet);
            controller.getView().createBullet(bullet);
            BulletThread bulletThread = new BulletThread(controller, bullet);
            bulletThread.start();

            try {
                Thread.sleep(delay);
            } catch (InterruptedException ignored) {}
        }
    }

}


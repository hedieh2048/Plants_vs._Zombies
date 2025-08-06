package controller.gameController;

import model.plants.*;
import model.zombies.*;

public class ZombieThread extends Thread {
    private final GameController controller;
    private Zombie zombie;
    private boolean running = true;
    private int iced=0;
    private int slow=0;

    public void setZombie(Zombie zombie) {
        this.zombie = zombie;
    }

    public void setIced(int iced) {
        this.iced = iced;
    }

    public void setSlow(int slow) {
        this.slow = slow;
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

        while (isRunning() && zombie.getColumn() >= 0) {
            int interval = 5000 / zombie.getSpeed();
            if(iced > 0) iced--;

            else {
                if(slow > 0){
                    slow--;
                    interval*=2;
                }
                controller.moveZombieStep(zombie, interval);
            }

            try {
                Thread.sleep(interval);
            } catch (InterruptedException ignored) {}
        }
    }
}


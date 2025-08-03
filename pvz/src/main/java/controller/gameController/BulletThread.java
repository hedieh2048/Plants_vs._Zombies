package controller.gameController;

import model.plants.*;
import model.zombies.*;

public class BulletThread extends Thread {
    private final GameController controller;
    private final Bullet bullet;

    public BulletThread(GameController controller, Bullet bullet) {
        this.controller = controller;
        this.bullet = bullet;
    }

    @Override
    public void run() {
        while (bullet.getColumn() < controller.getCols()) {
            boolean hit = controller.checkBulletCollision(bullet);
            if (hit) break;

            bullet.setColumn(bullet.getColumn() + 1);
            controller.getView().moveBullet(bullet);

            try {
                Thread.sleep(200);
            } catch (InterruptedException ignored) {}
        }

        controller.removeBullet(bullet);
    }
}


package controller.gameController;

import java.util.Random;

public class SunProducerThread extends Thread {
    private final GameController controller;
    private final int rows = 5;
    private final int cols = 9;
    private volatile boolean running = true;
    private final Random random = new Random();

    public SunProducerThread(GameController controller) {
        this.controller = controller;
    }

    public void stopThread() {
        running = false;
    }

    @Override
    public void run() {
        while (running) {
            try {
                Thread.sleep(10000);

                int row = random.nextInt(rows);
                int col = random.nextInt(cols);

                controller.getView().produceSun(row, col, 25);

            } catch (InterruptedException e) {
                running = false;
            }
        }
    }
}

package controller.gameController;

import model.plants.*;

public class SunProducerThread extends Thread {
    private final GameController controller;
    private final SunProducerPlant plant;
    private final int row, col;
    private boolean running = true;

    public SunProducerThread(GameController controller, SunProducerPlant plant, int row, int col) {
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
        int interval = plant.getCycleTime() * 1000;

        while (isRunning()) {
            controller.getView().produceSun(row, col, plant.getSunProduction());

            try {
                Thread.sleep(interval);
            } catch (InterruptedException ignored) {}
        }
    }
}


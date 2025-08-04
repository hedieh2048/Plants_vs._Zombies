package controller.gameController;

import model.plants.*;

public class SunProducerPlantThread extends Thread {
    private final GameController controller;
    private final SunProducerPlant plant;
    private final int row, col;
    private boolean running = true;
    private int suns=0;

    public SunProducerPlantThread(GameController controller, SunProducerPlant plant, int row, int col) {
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
            suns++;
            if(suns == 5)plant.setSunProduction(25);
            try {
                Thread.sleep(interval);
            } catch (InterruptedException ignored) {}
        }
    }
}


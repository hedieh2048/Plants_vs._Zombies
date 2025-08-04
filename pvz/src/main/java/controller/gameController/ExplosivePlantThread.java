package controller.gameController;


import model.plants.ExplosivePlant;

public class ExplosivePlantThread extends Thread {
    private final GameController controller;
    private final ExplosivePlant plant;
    private final int row, col;

    public ExplosivePlantThread(GameController controller, ExplosivePlant plant, int row, int col) {
        this.controller = controller;
        this.plant = plant;
        this.row = row;
        this.col = col;
    }

    @Override
    public void run() {
        try {
            Thread.sleep(1000);
        } catch (InterruptedException ignored) {}

        int radius = plant.getRadius();
        if(plant.getName().equals("IceShroom")) controller.freezeZombies();
        else controller.explodeAt(row, col, radius);
        controller.removePlant(row, col);
    }
}

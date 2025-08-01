package model.plants;

public class Bullet {
    private final ShooterPlant shooter;
    private int column;
    public Bullet(ShooterPlant shooter , int column){
        this.column=column;
        this.shooter=shooter;
    }

    public int getColumn() {
        return column;
    }

    public Plant getShooter() {
        return shooter;
    }

    public void setColumn(int column) {
        this.column = column;
    }
}

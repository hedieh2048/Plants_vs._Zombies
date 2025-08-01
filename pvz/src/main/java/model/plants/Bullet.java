package model.plants;

public class Bullet {
    private final ShooterPlant shooter;
    private int column;
    public Bullet(ShooterPlant shooter){
        this.column=shooter.getColumn();
        this.shooter=shooter;
    }

    public int getColumn() {
        return column;
    }

    public ShooterPlant getShooter() {
        return shooter;
    }

    public void setColumn(int column) {
        this.column = column;
    }
}

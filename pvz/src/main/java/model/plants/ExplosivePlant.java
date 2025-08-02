package model.plants;

public class ExplosivePlant extends Plant {
    private int damage;
    private int radius;

    public ExplosivePlant(PlantType type , int row , int column) {
        super(type.getName(), type.getSunCost() , type.getHealth() , row , column);
        this.damage = type.getDamage();
        this.radius = type.getRadius();
    }

    public int getDamage() {
        return damage;
    }

    public int getRadius() {
        return radius;
    }
}

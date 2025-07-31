package model.plants;

public class ExplosivePlant extends Plant {
    private int damage;
    private int radius;

    public ExplosivePlant(String name, int sunCost, int damage, int radius) {
        super(name, sunCost);
        this.damage = damage;
        this.radius = radius;
    }

    public int getDamage() {
        return damage;
    }

    public int getRadius() {
        return radius;
    }
}

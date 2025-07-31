package model.plants;

public class DefensivePlant extends Plant {
    private int health;

    public DefensivePlant(String name, int sunCost, int health) {
        super(name, sunCost);
        this.health = health;
    }

    public int getHealth() {
        return health;
    }
}

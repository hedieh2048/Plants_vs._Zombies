package model.plants;

public class DefensivePlant extends Plant {
    private int health;

    public DefensivePlant(PlantType type) {
        super(type.getName(), type.getSunCost());
        this.health = type.getHealth();
    }

    public int getHealth() {
        return health;
    }
}

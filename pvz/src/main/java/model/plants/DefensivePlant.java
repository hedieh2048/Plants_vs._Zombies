package model.plants;

public class DefensivePlant extends Plant {
    private int health;

    public DefensivePlant(PlantType type , int row , int column) {
        super(type.getName(), type.getSunCost() , row , column);
        this.health = type.getHealth();
    }

    public int getHealth() {
        return health;
    }
}

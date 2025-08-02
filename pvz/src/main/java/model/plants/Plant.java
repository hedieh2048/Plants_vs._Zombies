package model.plants;

public abstract class Plant{
    private final String name;
    private final int sunCost;
    private final int column;
    private final int row;
    private int health;

    public Plant(String name, int sunCost , int health , int row , int column) {
        this.name = name;
        this.sunCost = sunCost;
        this.health = health;
        this.column = column;
        this.row = row;
    }

    public String getName() {
        return name;
    }

    public int getSunCost() {
        return sunCost;
    }

    public int getColumn() {
        return column;
    }

    public int getRow() {
        return row;
    }

    public int getHealth() {
        return health;
    }

    public void setHealth(int health) {
        this.health = health;
    }
}

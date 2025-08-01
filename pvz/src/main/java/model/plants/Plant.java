package model.plants;

public abstract class Plant{
    private final String name;
    private final int sunCost;
    private final int column;
    private final int row;

    public Plant(String name, int sunCost , int row , int column) {
        this.name = name;
        this.sunCost = sunCost;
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
}

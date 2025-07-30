package model.plants;

public abstract class Plant{
    private String name;
    private int sunCost;

    public Plant(String name, int sunCost) {
        this.name = name;
        this.sunCost = sunCost;
    }

    public String getName() {
        return name;
    }

    public int getSunCost() {
        return sunCost;
    }
}

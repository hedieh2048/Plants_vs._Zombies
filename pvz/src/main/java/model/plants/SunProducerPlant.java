package model.plants;

public class SunProducerPlant extends Plant {
    private int sunProduction;
    private int cycleTime;

    public SunProducerPlant(PlantType type , int row , int column) {
        super(type.getName(), type.getSunCost(), type.getHealth() , row , column);
        this.sunProduction = type.getSunProduction();
        this.cycleTime = type.getCycleTime();
    }

    public int getCycleTime() {
        return cycleTime;
    }

    public int getSunProduction() {
        return sunProduction;
    }

    public void setSunProduction(int sunProduction) {
        this.sunProduction = sunProduction;
    }
}

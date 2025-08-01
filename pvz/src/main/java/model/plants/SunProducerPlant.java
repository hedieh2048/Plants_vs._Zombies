package model.plants;

public class SunProducerPlant extends Plant {
    private int sunPerCycle;
    private int cycleTime;

    public SunProducerPlant(PlantType type , int row , int column) {
        super(type.getName(), type.getSunCost() , row , column);
        this.sunPerCycle = type.getCycleTime();
        this.cycleTime = type.getCycleTime();
    }

    public int getCycleTime() {
        return cycleTime;
    }

    public int getSunPerCycle() {
        return sunPerCycle;
    }
}

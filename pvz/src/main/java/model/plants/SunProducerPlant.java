package model.plants;

public class SunProducerPlant extends Plant {
    private int sunPerCycle;
    private int cycleTime;

    public SunProducerPlant(PlantType type) {
        super(type.getName(), type.getSunCost());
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

package model.plants;

public class SunProducerPlant extends Plant {
    private int sunPerCycle;
    private int cycleTime;

    public SunProducerPlant(String name, int sunCost, int sunPerCycle, int cycleTime) {
        super(name, sunCost);
        this.sunPerCycle = sunPerCycle;
        this.cycleTime = cycleTime;
    }

    public int getCycleTime() {
        return cycleTime;
    }

    public int getSunPerCycle() {
        return sunPerCycle;
    }
}

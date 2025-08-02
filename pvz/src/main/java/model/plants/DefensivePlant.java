package model.plants;

public class DefensivePlant extends Plant {
    private final DefensivePlant backUp;

    public DefensivePlant(PlantType type , int row , int column) {
        super(type.getName(), type.getSunCost() , type.getHealth(), row , column);
        if(type.equals(PlantType.WALLNUT))
            backUp = new DefensivePlant(PlantType.HALFWALLNUT , row , column);
        else if(type.equals(PlantType.HALFWALLNUT))
            backUp = new DefensivePlant(PlantType.DYINGWALLNUT , row , column);
        else
            backUp = null;
    }

    public DefensivePlant getBackUp() {
        return backUp;
    }
}

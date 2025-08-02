package model.plants;

public class DefensivePlant extends Plant {

    public DefensivePlant(PlantType type , int row , int column) {
        super(type.getName(), type.getSunCost() , type.getHealth(), row , column);

    }

}

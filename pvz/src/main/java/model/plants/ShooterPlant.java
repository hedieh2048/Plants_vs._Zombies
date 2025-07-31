package model.plants;

public class ShooterPlant extends Plant {
    private int damage;
    private int fireRate;
    private BulletType bulletType;

    public ShooterPlant(PlantType type){
        super(type.getName() , type.getSunCost());
        this.damage = type.getDamage();
        this.fireRate = type.getFireRate();
        this.bulletType = type.getBulletType();
    }

    public int getFireRate() {
        return fireRate;
    }

    public int getDamage() {
        return damage;
    }

    public BulletType getBulletType() {
        return bulletType;
    }
}

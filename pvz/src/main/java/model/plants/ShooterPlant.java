package model.plants;

public class ShooterPlant extends Plant {
    private int damage;
    private int fireRate;
    private BulletType bulletType;

    public ShooterPlant(String name, int sunCost, int damage, int fireRate, BulletType bulletType) {
        super(name, sunCost);
        this.damage = damage;
        this.fireRate = fireRate;
        this.bulletType = bulletType;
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

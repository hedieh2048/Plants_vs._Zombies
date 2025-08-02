package model.plants;

public enum PlantType {
    PEASHOOTER("PeaShooter", "Shooter", 100, 20, 1, BulletType.NORMAL),
    SNOWPEA("SnowPea", "Shooter", 175, 15, 1, BulletType.ICE),
    REPEATER("Repeater", "Shooter", 200, 20, 2, BulletType.NORMAL),
    PUFFSHROOM("PuffShroom", "Shooter", 0, 10, 2, BulletType.SMOKE),
    FUMESHROOM("FumeShroom", "Shooter", 75, 25, 1, BulletType.SMOKE),
    SCAREDYSHROOM("ScaredyShroom", "Shooter", 125, 20, 2, BulletType.SMOKE),

    SUNFLOWER("Sunflower", "SunProducer", 50, 0, 0, null, 25, 10),
    SUNSHROOM("SunShroom", "SunProducer", 25, 0, 0, null, 15, 10),

    WALLNUT("WallNut", "Defensive", 50, 0, 0, null, 0, 0, 10),
    HALFWALLNUT("HalfWallNut", "Defensive", 50, 0, 0, null, 0, 0, 10),
    DYINGWALLNUT("DyingWallNut", "Defensive", 50, 0, 0, null, 0, 0, 10),

    CHERRYBOMB("CherryBomb", "Explosive", 150, 999, 0, null, 0, 0, 0, 1),
    ICESHROOM("IceShroom", "Explosive", 75, 0, 0, null, 0, 0, 0, 10),
    DOOMSHROOM("DoomShroom", "Explosive", 125, 999, 0, null, 0, 0, 0, 99);

    private final String name;
    private final String category;
    private final int sunCost;
    private final int damage;
    private final int fireRate;
    private final BulletType bulletType;
    private final int sunProduction;
    private final int cycleTime;
    private final int health;
    private final int radius;


    PlantType(String name, String category, int sunCost, int damage, int fireRate, BulletType bulletType) {
        this(name, category, sunCost, damage, fireRate, bulletType, 0, 0, 3, 0);
    }

    PlantType(String name, String category, int sunCost, int damage, int fireRate, BulletType bulletType, int sunProduction, int cycleTime) {
        this(name, category, sunCost, damage, fireRate, bulletType, sunProduction, cycleTime, 3, 0);
    }

    PlantType(String name, String category, int sunCost, int damage, int fireRate, BulletType bulletType, int sunProduction, int cycleTime, int health) {
        this(name, category, sunCost, damage, fireRate, bulletType, sunProduction, cycleTime, health, 0);
    }

    PlantType(String name, String category, int sunCost, int damage, int fireRate, BulletType bulletType, int sunProduction, int cycleTime, int health, int radius) {
        this.name = name;
        this.category = category;
        this.sunCost = sunCost;
        this.damage = damage;
        this.fireRate = fireRate;
        this.bulletType = bulletType;
        this.sunProduction = sunProduction;
        this.cycleTime = cycleTime;
        this.health = health;
        this.radius = radius;
    }

    public String getName() { return name; }
    public String getCategory() { return category; }
    public int getSunCost() { return sunCost; }
    public int getDamage() { return damage; }
    public int getFireRate() { return fireRate; }
    public BulletType getBulletType() { return bulletType; }
    public int getSunProduction() { return sunProduction; }
    public int getCycleTime() { return cycleTime; }
    public int getHealth() { return health; }
    public int getRadius() { return radius; }
}

package model.plants;

public enum PlantType {
    PEASHOOTER("PeaShooter", "Shooter", 100, 20, 1, BulletType.NORMAL , false),
    SNOWPEA("SnowPea", "Shooter", 175, 15, 1, BulletType.ICE , false),
    REPEATER("Repeater", "Shooter", 200, 20, 2, BulletType.NORMAL , false),
    PUFFSHROOM("PuffShroom", "Shooter", 0, 10, 2, BulletType.SMOKE , true),
    FUMESHROOM("FumeShroom", "Shooter", 75, 25, 1, BulletType.SMOKE , true),
    SCAREDYSHROOM("ScaredyShroom", "Shooter", 25, 20, 2, BulletType.SMOKE , true),

    SUNFLOWER("Sunflower", "SunProducer", 50, 0, 0, null, 25, 5 , false),
    SUNSHROOM("SunShroom", "SunProducer", 25, 0, 0, null, 15, 5 , true),

    WALLNUT("WallNut", "Defensive", 50, 0, 0, null, 0, 0, 2 , false),
    HALFWALLNUT("HalfWallNut", "Defensive", 0, 0, 0, null, 0, 0, 2 , false),
    DYINGWALLNUT("DyingWallNut", "Defensive", 0, 0, 0, null, 0, 0, 2 , false),

    CHERRYBOMB("CherryBomb", "Explosive", 150, 999, 0, null, 0, 0, 0, 1 , false),
    ICESHROOM("IceShroom", "Explosive", 75, 0, 0, null, 0, 0, 0, 10 , true),
    DOOMSHROOM("DoomShroom", "Explosive", 125, 999, 0, null, 0, 0, 0, 99 , true);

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
    private final boolean nightSpecial;


    PlantType(String name, String category, int sunCost, int damage, int fireRate, BulletType bulletType , boolean nightSpecial) {
        this(name, category, sunCost, damage, fireRate, bulletType, 0, 0, 1, 0 ,nightSpecial);
    }

    PlantType(String name, String category, int sunCost, int damage, int fireRate, BulletType bulletType, int sunProduction, int cycleTime , boolean nightSpecial) {
        this(name, category, sunCost, damage, fireRate, bulletType, sunProduction, cycleTime, 1, 0 , nightSpecial);
    }

    PlantType(String name, String category, int sunCost, int damage, int fireRate, BulletType bulletType, int sunProduction, int cycleTime, int health , boolean nightSpecial) {
        this(name, category, sunCost, damage, fireRate, bulletType, sunProduction, cycleTime, health, 0 , nightSpecial);
    }

    PlantType(String name, String category, int sunCost, int damage, int fireRate, BulletType bulletType, int sunProduction, int cycleTime, int health, int radius , boolean nightSpecial) {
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
        this.nightSpecial = nightSpecial;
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

    public boolean isNightSpecial() {
        return nightSpecial;
    }
}

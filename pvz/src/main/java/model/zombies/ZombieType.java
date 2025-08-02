package model.zombies;

public enum ZombieType {
    BASIC("BasicZombie",  100, 1, 10, false),
    CONEHEAD("ConeheadZombie",  100, 1, 10, true),
    FLAG("FlagZombie",  50, 2, 10, true),
    NEWSPAPER("NewspaperZombie",  50, 1, 10, true),
    LOSTNEWSPAPER("LostNewspaperZombie",  100, 2, 10, false),
    SCREENDOOR("ScreenDoorZombie",  200, 1, 10, true);

    private final String name;
    private final int health;
    private final int speed;
    private final int damage;
    private final boolean isResistant;

    ZombieType(String name, int health, int speed, int damage, boolean isResistant) {
        this.name = name;
        this.health = health;
        this.speed = speed;
        this.damage = damage;
        this.isResistant = isResistant;
    }

    public String getName() { return name; }
    public int getHealth() { return health; }
    public int getSpeed() { return speed; }
    public int getDamage() { return damage; }
    public boolean isResistant() { return isResistant; }
}

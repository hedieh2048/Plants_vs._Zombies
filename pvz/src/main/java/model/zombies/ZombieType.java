package model.zombies;

public enum ZombieType {
    BASIC("BasicZombie", "Base", 100, 1, 10, false, false),
    CONEHEAD("ConeheadZombie", "Resistant", 200, 1, 10, true, false),
    FLAG("FlagZombie", "Special", 150, 2, 10, false, true),
    NEWSPAPER("NewspaperZombie", "Special", 150, 1, 10, true, true),
    SCREENDOOR("ScreenDoorZombie", "Resistant", 300, 1, 10, true, false);

    private final String name;
    private final String category;
    private final int health;
    private final int speed;
    private final int damage;
    private final boolean isResistant;
    private final boolean hasSpecialAbility;

    ZombieType(String name, String category, int health, int speed, int damage, boolean isResistant, boolean hasSpecialAbility) {
        this.name = name;
        this.category = category;
        this.health = health;
        this.speed = speed;
        this.damage = damage;
        this.isResistant = isResistant;
        this.hasSpecialAbility = hasSpecialAbility;
    }

    public String getName() { return name; }
    public String getCategory() { return category; }
    public int getHealth() { return health; }
    public int getSpeed() { return speed; }
    public int getDamage() { return damage; }
    public boolean isResistant() { return isResistant; }
    public boolean hasSpecialAbility() { return hasSpecialAbility; }
}

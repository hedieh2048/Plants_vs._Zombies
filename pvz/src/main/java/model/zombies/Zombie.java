package model.zombies;

public  class Zombie {
    private int health;
    private int speed;
    private int damage;

    public Zombie(ZombieType type) {
        this.health = type.getHealth();
        this.speed = type.getSpeed();
        this.damage = type.getDamage();
    }

    public int getDamage() {
        return damage;
    }

    public int getHealth() {
        return health;
    }

    public int getSpeed() {
        return speed;
    }
}

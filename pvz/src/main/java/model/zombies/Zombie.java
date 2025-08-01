package model.zombies;

public  class Zombie {
    private int health;
    private final int speed;
    private final int damage;
    private final int row;
    private int column;

    public Zombie(ZombieType type , int row , int column) {
        this.health = type.getHealth();
        this.speed = type.getSpeed();
        this.damage = type.getDamage();
        this.column=column;
        this.row=row;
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

    public void setHealth(int health) {
        this.health = health;
    }

    public int getColumn() {
        return column;
    }

    public int getRow() {
        return row;
    }

    public void setColumn(int column) {
        this.column = column;
    }
}

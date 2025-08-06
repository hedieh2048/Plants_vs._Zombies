package controller.gameController;

import controller.playerController.PlayerController;
import model.plants.*;
import model.zombies.*;
import org.example.pvz.GameView;

import java.util.*;

public class GameController {
    private final PlayerController playerController = PlayerController.getPlayerController();

    private int level;

    private final int rows = 5;
    private final int cols = 9;

    private final Plant[][] plantGrid = new Plant[rows][cols];
    private final List<Zombie>[] zombieRows = new List[rows];
    private final List<Bullet> bullets = Collections.synchronizedList(new ArrayList<>());

    private final Map<Plant, Thread> plantThreads = new HashMap<>();
    private final Map<Zombie, Thread> zombieThreads = new HashMap<>();

    private ZombieSpawnerThread zombieSpawnerThread;
    private SunProducerThread sunProducerThread;
    private GameTimerThread gameTimerThread;

    private GameView view;

    private int sun = 50;

    public GameController(GameView view , int level) {
        for (int i = 0; i < rows; i++) {
            zombieRows[i] = Collections.synchronizedList(new ArrayList<>());
        }
        this.view=view;
        this.level=level;
    }

    public void setZombieSpawnerThread(ZombieSpawnerThread zombieSpawnerThread) {
        this.zombieSpawnerThread = zombieSpawnerThread;
    }

    public void setGameTimerThread(GameTimerThread gameTimerThread) {
        this.gameTimerThread = gameTimerThread;
    }
    public void setView(GameView view) {
        this.view = view;
    }

    public void setSunProducerThread(SunProducerThread sunProducerThread) {
        this.sunProducerThread = sunProducerThread;
    }
    public ZombieSpawnerThread getZombieSpawnerThread() {
        return zombieSpawnerThread;
    }
    public GameView getView() {
        return view;
    }

    public List<Zombie>[] getZombieRows() {
        return zombieRows;
    }

    public int getLevel() {
        return level;
    }

    public synchronized int getSun() {
        return sun;
    }

    public synchronized void addSun(int amount) {
        sun += amount;
    }

    public synchronized void spendSun(int amount) {
        sun -= amount;
    }

    public boolean plant(Plant plant, int row, int col) {
        if (plantGrid[row][col] != null || sun < plant.getSunCost()) return false;

        plantGrid[row][col] = plant;
        spendSun(plant.getSunCost());

        Thread thread = null;

        if (plant instanceof ShooterPlant) {
            thread = new ShooterThread(this, (ShooterPlant) plant, row, col);
        } else if (plant instanceof SunProducerPlant) {
            thread = new SunProducerPlantThread(this, (SunProducerPlant) plant, row, col);
        } else if (plant instanceof ExplosivePlant) {
            thread = new ExplosivePlantThread(this, (ExplosivePlant) plant, row, col);
        }

        if (thread != null) {
            thread.start();
            plantThreads.put(plant, thread);
        }

        return true;
    }

    public void removePlant(int row, int col) {
        Plant plant = plantGrid[row][col];
        if (plant == null) return;

        if(plant instanceof DefensivePlant && !plant.getName().equals("DyingWallNut")){
            plantGrid[row][col] = ((DefensivePlant) plant).getBackUp();
            view.updateCell(row , col , ((DefensivePlant) plant).getBackUp());
            return;
        }

        Thread thread = plantThreads.remove(plant);
        if (thread instanceof ShooterThread) ((ShooterThread)thread).stopThread();
        else if (thread instanceof SunProducerPlantThread) ((SunProducerPlantThread)thread).stopThread();

        plantGrid[row][col] = null;

        view.clearCell(row , col);
    }
    public boolean checkScared(ShooterPlant plant){
        for (int r = plant.getRow()-2; r <= plant.getRow()+2 ; r++) {
            if (r < 0 || r >= rows) continue;

            List<Zombie> zombies = zombieRows[r];
            synchronized (zombies) {
                for (Zombie zombie : zombies) {
                    if (Math.abs(zombie.getColumn() - plant.getColumn()) <= 2) {
                        view.setScared(true , plant);
                        return true;
                    }
                }
            }
        }
        view.setScared(false , plant);
        return false;
    }

    public void spawnZombie(ZombieType type, int row) {
        Zombie zombie = new Zombie(type , row , cols);
        zombieRows[row].add(zombie);

        ZombieThread thread = new ZombieThread(this, zombie);
        thread.start();
        zombieThreads.put(zombie, thread);
        view.createZombie(zombie);
    }
    public void changeZombie(Zombie zombie){
        zombie.getBackUp().setColumn(zombie.getColumn());
        Thread thread = zombieThreads.remove(zombie);
        ((ZombieThread)thread).setZombie(zombie.getBackUp());
        zombieThreads.put(zombie.getBackUp() , thread);
        zombieRows[zombie.getRow()].add(zombie.getBackUp());
        zombieRows[zombie.getRow()].remove(zombie);
        view.changeZombie(zombie);
    }

    public void moveZombieStep(Zombie zombie , int interval) {
        int row = zombie.getRow();
        int col = zombie.getColumn();
        int next = col - 1;

        if (next < 0) {
            view.endGame("lose");
            playerController.increaseLosses();
            stopGame();
            return;
        }

        Plant plant = plantGrid[row][next];
        if (plant != null) {
            view.attackZombie(zombie);
            int newHealthPlant = plant.getHealth() - zombie.getDamage();
            plant.setHealth(newHealthPlant);
            if (newHealthPlant < 0) {
                removePlant(row, next);
            }
        }
        else {

            zombie.setColumn(next);
            view.moveZombie(zombie , interval);
        }
    }
    public boolean allZombiesDead(){
        for(List zombies : zombieRows){
            if(!zombies.isEmpty())
                return false;
        }
        return true;
    }

    public void addBullet(Bullet bullet) {
        bullets.add(bullet);
    }

    public void removeBullet(Bullet bullet) {
        bullets.remove(bullet);
        view.removeBullet(bullet);
    }

    public boolean checkBulletCollision(Bullet bullet) {
        List<Zombie> zombies = zombieRows[bullet.getShooter().getRow()];
        synchronized (zombies) {
            for (int i = 0; i < zombies.size() ; i++) {
                Zombie zombie = zombies.get(i);
                if (zombie.getColumn() == bullet.getColumn()) {
                    if(bullet.getShooter().getBulletType() == BulletType.ICE)
                        ((ZombieThread)zombieThreads.get(zombie)).setSlow(1);
                    if(!bullet.getShooter().getName().equals("FumeShroom"))
                        removeBullet(bullet);
                    if(bullet.getShooter().getName().equals("FumeShroom") && zombie.getName().equals("ScreenDoorZombie"))
                        zombie.getBackUp().setHealth(zombie.getBackUp().getHealth() - bullet.getShooter().getDamage());
                    else zombie.setHealth(zombie.getHealth() - bullet.getShooter().getDamage());
                    if((zombie.getBackUp()!=null && zombie.getBackUp().getHealth()<=0)){
                        view.dieZombie(zombie);
                        removeZombie(zombie);
                    }
                    if (zombie.getHealth() <= 0) {
                        if(zombie.getBackUp() == null) {
                            view.dieZombie(zombie);
                            removeZombie(zombie);
                        }
                        else changeZombie(zombie);
                    }
                    return true;
                }
            }
        }
        return false;
    }
    public void removeZombie(Zombie zombie){
        Thread thread = zombieThreads.remove(zombie);
        ((ZombieThread) thread).stopThread();
        zombieRows[zombie.getRow()].remove(zombie);
    }

    public void explodeAt(int row, int col, int radius) {
        for (int r = row - radius; r <= row + radius; r++) {
            if (r < 0 || r >= rows) continue;

            List<Zombie> zombies = zombieRows[r];
            synchronized (zombies) {
                for (int i = zombies.size() - 1; i >= 0; i--) {
                    Zombie zombie = zombies.get(i);
                    if (Math.abs(zombie.getColumn() - col) <= radius) {
                        view.explodeZombie(zombie);
                        removeZombie(zombie);

                    }
                }
            }
        }
    }
    public void freezeZombies(){
        for (int i = 0 ; i<rows ; i++) {
            List<Zombie> zombies = zombieRows[i];
            synchronized (zombies) {
                for (Zombie zombie : zombies) {
                    ZombieThread zombieThread = (ZombieThread) zombieThreads.get(zombie);
                    zombieThread.setSlow(1);
                    zombieThread.setIced(2);
                }
            }
        }
    }
    public void stopGame() {
        zombieSpawnerThread.stopSpawning();
        sunProducerThread.stopThread();
        gameTimerThread.stopTimer();

        for (Thread t : plantThreads.values()) {
            if (t instanceof ShooterThread s) s.stopThread();
            else if (t instanceof SunProducerPlantThread s) s.stopThread();
        }

        for (Thread thread : zombieThreads.values()) {
            ((ZombieThread)thread).stopThread();
        }


        plantThreads.clear();
        zombieThreads.clear();
    }


}

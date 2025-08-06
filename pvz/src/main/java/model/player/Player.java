package model.player;

import model.plants.Plant;

import java.util.ArrayList;
import java.util.List;

public class Player {
    private int id;
    private String username;
    private String password;
    private List<String> unlockedPlants = new ArrayList<>();
    private int currentLevel;
    private int losses;
    private int wins;

    public Player(int id , String username, String password) {
        this.id = id;
        this.username = username;
        this.password = password;
        this.currentLevel = 1;
        unlockedPlants.add("SUNFLOWER");
        unlockedPlants.add("PEASHOOTER");
    }

    public String getPassword() {
        return password;
    }

    public String getUsername() {
        return username;
    }

    public int getCurrentLevel() {
        return currentLevel;
    }

    public int getId() {
        return id;
    }

    public List<String> getUnlockedPlants() {
        return unlockedPlants;
    }
    public int getLosses() {
        return losses;
    }

    public int getWins() {
        return wins;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setCurrentLevel(int currentLevel) {
        this.currentLevel = currentLevel;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setLosses(int losses) {
        this.losses = losses;
    }

    public void setWins(int wins) {
        this.wins = wins;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setUnlockedPlants(List<String> unlockedPlants) {
        this.unlockedPlants = unlockedPlants;
    }
}

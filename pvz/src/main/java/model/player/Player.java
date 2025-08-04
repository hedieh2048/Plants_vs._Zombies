package model.player;

import model.plants.Plant;

import java.util.ArrayList;
import java.util.List;

public class Player {
    private final int id;
    private String username;
    private String password;
    private final List<Plant> unlockedPlants = new ArrayList<>();
    private int currentLevel;
    private static int count;

    public Player(String username, String password) {
        this.id = ++count;
        this.username = username;
        this.password = password;
        this.currentLevel = 1;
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

    public void setPassword(String password) {
        this.password = password;
    }

    public void setCurrentLevel(int currentLevel) {
        this.currentLevel = currentLevel;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public List<Plant> getUnlockedPlants() {
        return unlockedPlants;
    }
}

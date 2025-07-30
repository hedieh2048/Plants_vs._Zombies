package model;

public class Player {
    private String id;
    private String username;
    private String password;
    private int currentLevel;

    public Player(String id, String username, String password, int currentLevel) {
        this.id = id;
        this.username = username;
        this.password = password;
        this.currentLevel = currentLevel;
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

    public String getId() {
        return id;
    }
    public void setId(String id) {
        this.id = id;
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

}

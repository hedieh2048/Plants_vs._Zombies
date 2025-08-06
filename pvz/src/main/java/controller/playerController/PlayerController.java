package controller.playerController;

import model.plants.Plant;
import model.player.Player;

public class PlayerController {
    private Player currentPlayer;
    private final DatabaseManager database = new DatabaseManager();
    static private PlayerController playerController;

    private PlayerController(){}

    public static PlayerController getPlayerController() {
        if(playerController == null)
            playerController = new PlayerController();
        return playerController;
    }

    public boolean login(String username, String password) {
        Player player = database.getPlayer(username);
        if (player != null && player.getPassword().equals(password)) {
            this.currentPlayer = player;
            return true;
        }
        return false;
    }

    public boolean signup(String username, String password) {
        if (database.getPlayer(username) != null) return false;
        Player player = new Player(database.getLastId()+1 ,username, password);
        database.savePlayer(player);
        this.currentPlayer = player;
        return true;
    }

    public void saveProgress() {
        if (currentPlayer != null) {
            database.updatePlayer(currentPlayer);
        }
    }

    public Player getCurrentPlayer() {
        return currentPlayer;
    }

    public void increaseWins(int level) {
        currentPlayer.setWins(currentPlayer.getWins() + 1);
        if(level == currentPlayer.getCurrentLevel()){
            if(level==1){
                unlockPlant("SNOWPEA");
                unlockPlant("CHERRYBOMB");
            }
            if(level==2){
                unlockPlant("WALLNUT");
                unlockPlant("REPEATER");
            }
            if(level == 3){
                unlockPlant("SUNSHROOM");
                unlockPlant("PUFFSHROOM");
            }
            if(level == 4){
                unlockPlant("DOOMSHROOM");
                unlockPlant("FUMESHROOM");
            }
            if(level == 5){
                unlockPlant("ICESHROOM");
                unlockPlant("SCAREDYSHROOM");
            }
            currentPlayer.setCurrentLevel(currentPlayer.getCurrentLevel()+1);
            saveProgress();
        }
    }

    public void increaseLosses() {
        currentPlayer.setLosses(currentPlayer.getLosses() + 1);
        saveProgress();

    }

    public void unlockPlant(String plantName) {
        currentPlayer.getUnlockedPlants().add(plantName);
    }
}

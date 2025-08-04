package controller.playerController;

import model.player.Player;

import java.sql.*;
import java.util.*;

public class DatabaseManager {
    private static final String URL = "jdbc:mysql://localhost:3306/pvz_game";
    private static final String USER = "your_username";
    private static final String PASSWORD = "your_password";

    public DatabaseManager() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    public Player getPlayer(String username) {
        String command = "SELECT * FROM players WHERE username = ?";
        try  {
            ResultSet rs = new MySQLConnection().ExecuteQuery(command);
            if (rs.next()) {
                Player player = new Player(rs.getString("username"), rs.getString("password"));
                player.setId(rs.getInt("id"));
                player.setCurrentLevel(rs.getInt("level"));
                player.setWins(rs.getInt("wins"));
                player.setLosses(rs.getInt("losses"));

                String unlocked = rs.getString("unlocked_plants");
                if (unlocked != null && !unlocked.isEmpty()) {
                    player.setUnlockedPlants(Arrays.asList(unlocked.split(",")));
                }

                return player;
            }

        } catch (SQLException e) {
            return null;
        }

        return null;
    }

    public void savePlayer(Player player) {
        String command =String.format( "INSERT INTO players (id, username, password, level, wins, losses, unlocked_plants) VALUES (%d, %s, %s, %d, %d, %d, %s)" ,player.getId(), player.getUsername() , player.getPassword() , player.getCurrentLevel() , player.getWins() , player.getWins() , String.join(",", player.getUnlockedPlants()));
        MySQLConnection sql = new MySQLConnection();
        sql.executeSQL(command);
    }

    public void updatePlayer(Player player) {
        String command = String.format("UPDATE players SET username = %s, password = %s, level = %d, wins = %d, losses = %d, unlocked_plants = %s WHERE id = %d" , player.getUsername() , player.getPassword() , player.getCurrentLevel() , player.getWins() , player.getLosses() , String.join(",", player.getUnlockedPlants()) , player.getId());
        MySQLConnection sql = new MySQLConnection();
        sql.executeSQL(command);
    }
}


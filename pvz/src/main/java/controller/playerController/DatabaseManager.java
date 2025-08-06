package controller.playerController;

import model.player.Player;

import java.sql.*;
import java.util.*;

public class DatabaseManager {
    public Player getPlayer(String username) {
        String command = String.format("SELECT * FROM players WHERE username = '%s' " , username);
        try  {
            ResultSet rs = new MySQLConnection().ExecuteQuery(command);
            if(rs == null)return null;
            if (rs.next()) {
                Player player = new Player(0 ,rs.getString("username"), rs.getString("password"));
                player.setId(rs.getInt("id"));
                player.setCurrentLevel(rs.getInt("level"));
                player.setWins(rs.getInt("wins"));
                player.setLosses(rs.getInt("losses"));

                String unlocked = rs.getString("unlocked_plants");
                if (unlocked != null && !unlocked.isEmpty()) {
                    player.setUnlockedPlants(new ArrayList<>(Arrays.asList(unlocked.split(","))));
                }

                return player;
            }

        } catch (Exception e) {
            return null;
        }

        return null;
    }

    public void savePlayer(Player player) {
        String command =String.format( "INSERT INTO players (id, username, password, level, wins, losses, unlocked_plants) VALUES (%d, '%s', '%s', %d, %d, %d, '%s')" ,player.getId(), player.getUsername() , player.getPassword() , player.getCurrentLevel() , player.getWins() , player.getWins() , String.join(",", player.getUnlockedPlants()));
        MySQLConnection sql = new MySQLConnection();
        sql.executeSQL(command);

    }

    public void updatePlayer(Player player) {
        String command = String.format("UPDATE players SET username = '%s', password = '%s', level = %d, wins = %d, losses = %d, unlocked_plants = '%s' WHERE id = %d" , player.getUsername() , player.getPassword() , player.getCurrentLevel() , player.getWins() , player.getLosses() , String.join(",", player.getUnlockedPlants()) , player.getId());
        MySQLConnection sql = new MySQLConnection();
        sql.executeSQL(command);
    }
    public int getLastId() {
        String command = "SELECT MAX(id) FROM players";
        try {
            ResultSet rs = new MySQLConnection().ExecuteQuery(command);
            if (rs != null && rs.next()) {
                return rs.getInt(1);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 1;
    }
    public List<Player> getAllPlayersSorted() {
        List<Player> players = new ArrayList<>();
        String query = "SELECT * FROM players ORDER BY wins DESC, losses ASC";
        try {
            ResultSet rs = new MySQLConnection().ExecuteQuery(query);
            while (rs != null && rs.next()) {
                Player player = new Player(0 , rs.getString("username"), rs.getString("password"));
                player.setId(rs.getInt("id"));
                player.setCurrentLevel(rs.getInt("level"));
                player.setWins(rs.getInt("wins"));
                player.setLosses(rs.getInt("losses"));

                String unlocked = rs.getString("unlocked_plants");
                if (unlocked != null && !unlocked.isEmpty()) {
                    player.setUnlockedPlants(new ArrayList<>(Arrays.asList(unlocked.split(","))));
                }

                players.add(player);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return players;
    }


}


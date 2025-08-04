package controller.playerController;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class MySQLConnection{
    String URL = "jdbc:mysql://localhost/database";
    String username = "root";
    String password = "";

    boolean executeSQL(String command){
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection connection = DriverManager.getConnection(URL, username, password);
            Statement statement = connection.prepareStatement(command);
            statement.execute(command);
            connection.close();
            return true;
        }
        catch (Exception e) {
            return false;
        }
    }
    ResultSet ExecuteQuery(String command){
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection connection = DriverManager.getConnection(URL, username, password);
            Statement statement = connection.prepareStatement(command);
            ResultSet resultSet = statement.executeQuery(command);
            return resultSet;
        }
        catch (Exception e) {
            return null;
        }
    }
}


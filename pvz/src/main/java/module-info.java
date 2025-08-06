module org.example.pvz {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires mysql.connector.j;
    requires javafx.media;


    opens org.example.pvz to javafx.fxml;
    exports org.example.pvz;
}
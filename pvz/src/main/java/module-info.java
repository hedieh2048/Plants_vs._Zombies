module org.example.pvz {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;


    opens org.example.pvz to javafx.fxml;
    exports org.example.pvz;
}
module org.example.pvz {
    requires javafx.controls;
    requires javafx.fxml;


    opens org.example.pvz to javafx.fxml;
    exports org.example.pvz;
}
module com.example.aplikacia_2 {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;


    opens com.example.aplikacia_2 to javafx.fxml;
    exports com.example.aplikacia_2;
}
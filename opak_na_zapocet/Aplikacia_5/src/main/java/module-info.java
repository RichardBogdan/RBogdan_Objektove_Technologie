module com.example.aplikacia_5 {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.aplikacia_5 to javafx.fxml;
    exports com.example.aplikacia_5;
}
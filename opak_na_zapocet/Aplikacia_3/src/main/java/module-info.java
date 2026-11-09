module com.example.aplikacia_3 {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.aplikacia_3 to javafx.fxml;
    exports com.example.aplikacia_3;
}
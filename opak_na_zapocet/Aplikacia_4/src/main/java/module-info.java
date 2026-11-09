module com.example.aplikacia_4 {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.aplikacia_4 to javafx.fxml;
    exports com.example.aplikacia_4;
}
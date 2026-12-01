module com.example.zadanie_2 {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;

    opens com.example.zadanie_2 to javafx.fxml;
    exports com.example.zadanie_2;
}
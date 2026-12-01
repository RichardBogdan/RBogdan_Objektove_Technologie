module com.example.seminar_09_2 {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;

    opens com.example.seminar_09_2 to javafx.fxml;
    exports com.example.seminar_09_2;
}
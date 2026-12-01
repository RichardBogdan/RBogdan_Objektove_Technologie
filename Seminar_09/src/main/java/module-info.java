module com.example.seminar_09 {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;


    opens com.example.seminar_09 to javafx.fxml;
    exports com.example.seminar_09;
}
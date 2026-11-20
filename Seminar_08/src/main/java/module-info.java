module com.example.seminar_8 {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;


    opens com.example.seminar_8 to javafx.fxml;
    exports com.example.seminar_8;
}
module com.example.seminar_6 {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.seminar_6 to javafx.fxml;
    exports com.example.seminar_6;
}
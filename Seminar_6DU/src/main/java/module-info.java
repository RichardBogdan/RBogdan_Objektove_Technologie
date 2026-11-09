module com.example.seminar_6du {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.seminar_6du to javafx.fxml;
    exports com.example.seminar_6du;
}
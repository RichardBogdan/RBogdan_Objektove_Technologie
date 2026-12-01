module com.example.opakovanie_sql {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.opakovanie_sql to javafx.fxml;
    exports com.example.opakovanie_sql;
}
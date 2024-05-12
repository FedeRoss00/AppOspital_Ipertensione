module com.example.progettoing2023 {
    requires javafx.controls;
    requires javafx.fxml;
            
    requires org.controlsfx.controls;
    requires java.sql;
    requires org.xerial.sqlitejdbc;

    opens com.example.progettoing2023 to javafx.fxml;
    exports com.example.progettoing2023;
    exports com.example.progettoing2023.Controller;
    opens com.example.progettoing2023.Controller to javafx.fxml;
}
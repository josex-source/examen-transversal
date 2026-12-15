module org.example.examen {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires com.oracle.database.jdbc;

    opens org.example.examen to javafx.fxml;
    opens Conexion to javafx.fxml;
    opens Controller to javafx.fxml;
    opens Model to javafx.base, javafx.fxml;

    exports org.example.examen;
    exports Conexion;
    exports Controller;
    exports DAO;
    exports Model;
}
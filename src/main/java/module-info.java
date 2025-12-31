module lk.ijse {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires transitive javafx.graphics;
    requires javafx.base;

    opens lk.ijse.controller to javafx.fxml;
    opens lk.ijse.dto to javafx.fxml, javafx.base;
    opens lk.ijse.dto.tm to javafx.base, javafx.fxml;
    opens lk.ijse.entity to javafx.fxml;
    exports lk.ijse;
}

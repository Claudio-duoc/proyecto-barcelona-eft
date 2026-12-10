module cl.duoc.barcelona {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;

    opens cl.duoc.barcelona to javafx.fxml;
    opens cl.duoc.barcelona.controller to javafx.fxml;
    opens cl.duoc.barcelona.model to javafx.base;

    exports cl.duoc.barcelona;
    exports cl.duoc.barcelona.controller;
    exports cl.duoc.barcelona.model;
}

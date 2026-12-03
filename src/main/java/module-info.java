module app.gamestore {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;

    opens app.gamestore.app to javafx.fxml;
    opens app.gamestore.controller to javafx.fxml;
    opens app.gamestore.modules to javafx.fxml;

    exports app.gamestore.app;
    exports app.gamestore.controller;
    exports app.gamestore.modules;
}
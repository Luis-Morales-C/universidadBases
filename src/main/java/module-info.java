module co.edu.uniquindio.universidadbases {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;


    opens co.edu.uniquindio.universidadbases.controller to javafx.fxml;
    opens co.edu.uniquindio.universidadbases to javafx.fxml;
    exports co.edu.uniquindio.universidadbases;
}
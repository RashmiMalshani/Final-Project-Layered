module lk.ijse.myfinal {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires net.sf.jasperreports.core;

    opens lk.ijse.myfinal.controller to javafx.fxml;
    opens lk.ijse.myfinal.dto.tm to java.base;
    exports lk.ijse.myfinal;
    exports lk.ijse.myfinal.controller;
    exports lk.ijse.myfinal.dto;
    exports lk.ijse.myfinal.dto.tm;
}
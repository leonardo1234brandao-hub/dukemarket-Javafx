module br.dev.cerol.dukemarket.javafx {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.base;
    
    requires java.sql;

    opens br.dev.cerol.dukemarket.javafx to javafx.fxml;
    opens br.dev.cerol.dukemarket.javafx.controller to javafx.fxml;
    
    exports br.dev.cerol.dukemarket.javafx;
    exports br.dev.cerol.dukemarket.javafx.controller;
    exports br.dev.cerol.dukemarket.javafx.DAO;
    exports br.dev.cerol.dukemarket.javafx.model;
    exports connection;
    
    requires mysql.connector.java;
    
}

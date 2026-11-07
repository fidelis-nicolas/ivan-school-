package com.app.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnect {
    public static Connection connect() throws SQLException {
        String url = System.getProperty("school.db.url", "jdbc:mysql://localhost:3306/practice_school");
        String user = System.getProperty("school.db.user", "root");
        String password = System.getProperty("school.db.password", "");
        return DriverManager.getConnection(url, user, password);
    }
}

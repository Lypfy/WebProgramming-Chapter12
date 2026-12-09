package io.github.lypfy.chapter12jbdc.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConfig {
    private static final String URL = "jdbc:postgresql://localhost:5432/chapter12";
    private static final String USERNAME = "postgres";
    private static final String PASSWORD = "12345";

    public static Connection getConnection() throws SQLException {
        try {
            Class.forName("org.postgresql.Driver");
        } catch (ClassNotFoundException e) {
            throw new SQLException("Không tìm thấy PostgreSQL JDBC Driver", e);
        }
            
        return DriverManager.getConnection(URL, USERNAME, PASSWORD);
    }
}

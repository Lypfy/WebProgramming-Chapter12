package io.github.lypfy.chapter12jbdc.config;

import java.sql.Connection;
import java.sql.SQLException;

import javax.naming.InitialContext;
import javax.naming.NamingException;
import javax.sql.DataSource;

public class ConnectionPool {
    private static ConnectionPool pool;
    private final DataSource dataSource;

    private ConnectionPool() throws SQLException {
        try {
            InitialContext context = new InitialContext();
            dataSource = (DataSource) context.lookup("java:comp/env/jdbc/chapter12");
        } catch (NamingException e) {
            throw new SQLException("Cannot find Tomcat DataSource jdbc/murach", e);
        }
    }

    public static synchronized ConnectionPool getInstance() throws SQLException {
        if (pool == null) {
            pool = new ConnectionPool();
        }
        return pool;
    }

    public Connection getConnection() throws SQLException {
        return dataSource.getConnection();
    }

    public void freeConnection(Connection connection) throws SQLException {
        if (connection != null) {
            connection.close();
        }
    }
}

package io.github.lypfy.chapter12jbdc.config;

import java.sql.Connection;
import java.sql.SQLException;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;
import org.postgresql.ds.PGSimpleDataSource;

public class DatabaseConfig {
    private static final String URL = System.getenv("DB_URL");
    private static final String USERNAME = System.getenv("DB_USERNAME");
    private static final String PASSWORD = System.getenv("DB_PASSWORD");

    private static HikariDataSource connectionPool;
    private static boolean poolClosed;

    public static Connection getConnection() throws SQLException {
        return createPostgresDataSource().getConnection();
    }

    public static Connection getPooledConnection() throws SQLException {
        return getConnectionPool().getConnection();
    }

    private static synchronized HikariDataSource getConnectionPool() throws SQLException {
        if (poolClosed) {
            throw new SQLException("The user connection pool is closed");
        }
        if (connectionPool == null) {
            connectionPool = createConnectionPool();
        }
        return connectionPool;
    }

    private static HikariDataSource createConnectionPool() throws SQLException {
        HikariConfig config = new HikariConfig();
        config.setPoolName("UserDAO-Pool");
        config.setDataSource(createPostgresDataSource());
        config.setMaximumPoolSize(5);
        config.setMinimumIdle(0);
        config.setConnectionTimeout(15_000);
        config.setInitializationFailTimeout(-1);
        return new HikariDataSource(config);
    }

    private static PGSimpleDataSource createPostgresDataSource() throws SQLException {
        if (URL == null || URL.isBlank()) {
            throw new SQLException("DB_URL is required");
        }

        PGSimpleDataSource postgres = new PGSimpleDataSource();
        try {
            postgres.setUrl(URL);
        } catch (IllegalArgumentException e) {
            // The driver's exception can contain the full JDBC URL.
            throw new SQLException("DB_URL must be a valid PostgreSQL JDBC URL");
        }
        if (USERNAME != null) {
            postgres.setUser(USERNAME);
        }
        if (PASSWORD != null) {
            postgres.setPassword(PASSWORD);
        }
        return postgres;
    }

    static synchronized void closeConnectionPool() {
        poolClosed = true;
        if (connectionPool != null) {
            connectionPool.close();
        }
    }
}

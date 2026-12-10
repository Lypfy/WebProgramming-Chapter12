package io.github.lypfy.chapter12jbdc.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import io.github.lypfy.chapter12jbdc.config.ConnectionPool;
import io.github.lypfy.chapter12jbdc.model.User;

public class UserDAO {
    private static final String INSERT_SQL = """
        INSERT INTO public.users (email, firstname, lastname)
        VALUES (?, ?, ?)
        ON CONFLICT (email) DO NOTHING
        """;
    private static final String UPDATE_SQL = """
        UPDATE public.users
        SET firstname = ?, lastname = ?
        WHERE email = ?
        """;
    private static final String DELETE_SQL = "DELETE FROM public.users WHERE email = ?";

    public int insert(User user) throws SQLException {
        ConnectionPool pool = ConnectionPool.getInstance();
        try (Connection connection = pool.getConnection();
             PreparedStatement statement = connection.prepareStatement(INSERT_SQL)) {
            statement.setString(1, user.getEmail());
            statement.setString(2, user.getFirstName());
            statement.setString(3, user.getLastName());
            return statement.executeUpdate();
        }
    }

    public int update(User user) throws SQLException {
        ConnectionPool pool = ConnectionPool.getInstance();
        try (Connection connection = pool.getConnection();
             PreparedStatement statement = connection.prepareStatement(UPDATE_SQL)) {
            statement.setString(1, user.getFirstName());
            statement.setString(2, user.getLastName());
            statement.setString(3, user.getEmail());
            return statement.executeUpdate();
        }
    }

    public int delete(User user) throws SQLException {
        ConnectionPool pool = ConnectionPool.getInstance();
        try (Connection connection = pool.getConnection();
             PreparedStatement statement = connection.prepareStatement(DELETE_SQL)) {
            statement.setString(1, user.getEmail());
            return statement.executeUpdate();
        }
    }
}

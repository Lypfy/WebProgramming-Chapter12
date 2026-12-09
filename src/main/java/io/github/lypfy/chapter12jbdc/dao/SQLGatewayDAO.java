package io.github.lypfy.chapter12jbdc.dao;

import java.sql.Statement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;

import io.github.lypfy.chapter12jbdc.config.DatabaseConfig;
import io.github.lypfy.chapter12jbdc.util.SQLUtil;

public class SQLGatewayDAO {
    public String execute(String sql) throws SQLException {
        try (Connection connection = DatabaseConfig.getConnection();
            Statement statement = connection.createStatement()) {
                statement.setQueryTimeout(10);
                statement.setMaxRows(100);
                boolean hasResultSet = statement.execute(sql);

                if (hasResultSet) {
                    try (ResultSet resultSet = statement.getResultSet()) {
                        return SQLUtil.getHtmlTable(resultSet);
                    }
                }

                int affectedRows = statement.getUpdateCount();

                return "<p> The statement executed successfully.<br>"
                    + affectedRows
                    + " row(s) affected.</p>";
            }
    }

}

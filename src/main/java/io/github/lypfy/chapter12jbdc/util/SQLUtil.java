package io.github.lypfy.chapter12jbdc.util;

import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;

public class SQLUtil {
    public static String getHtmlTable(ResultSet resultSet)
        throws SQLException {
            StringBuilder html = new StringBuilder();

            ResultSetMetaData metadata = resultSet.getMetaData();
            int columnCount = metadata.getColumnCount();

            html.append("<table>");
            html.append("<tr>");
        
            for (int i = 1; i <= columnCount; i++) {
                html.append("<th>");
                html.append(metadata.getColumnName(i));
                html.append("</th>");

            }
            
            html.append("</tr>");

            while (resultSet.next()) {
                html.append("<tr>");

                for (int i = 1; i <= columnCount; i++) {
                    html.append("<td>");
                    html.append(resultSet.getString(i));
                    html.append("</td>");
                }

                html.append("</tr>");

            }

            html.append("</table>");
            return html.toString();
        }
}

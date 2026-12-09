package io.github.lypfy.chapter12jbdc.controller;

import java.io.IOException;
import java.sql.SQLException;

import io.github.lypfy.chapter12jbdc.dao.SQLGatewayDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(urlPatterns = {"", "/sqlGateway"})
public class SQLGatewayServlet extends HttpServlet {
    private static final String VIEW = "/WEB-INF/views/index.jsp";

    private final SQLGatewayDAO dao = new SQLGatewayDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {
            request.getRequestDispatcher(VIEW).forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        String sqlStatement = request.getParameter("sqlStatement");
        String sqlResult;

        if (sqlStatement == null || sqlStatement.isBlank()) {
            sqlResult = "Please enter an SQL statement.";
        } else {
            try {
                sqlResult = dao.execute(sqlStatement.trim());
            } catch (SQLException e) {
                request.setAttribute("sqlError", "SQL error: " + e.getMessage());
                sqlResult = "";
            }
        }

        request.setAttribute("sqlStatement", sqlStatement);
        request.setAttribute("sqlResult", sqlResult);

        request.getRequestDispatcher(VIEW).forward(request, response);
    }
}

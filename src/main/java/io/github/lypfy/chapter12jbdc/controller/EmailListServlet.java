package io.github.lypfy.chapter12jbdc.controller;

import java.io.IOException;
import java.sql.SQLException;

import io.github.lypfy.chapter12jbdc.dao.UserDAO;
import io.github.lypfy.chapter12jbdc.model.User;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(urlPatterns = {"", "/emailList"})
public class EmailListServlet extends HttpServlet {
    private static final String FORM_VIEW = "/WEB-INF/views/index.jsp";
    private static final String THANKS_VIEW = "/WEB-INF/views/thanks.jsp";

    private final UserDAO userDAO = new UserDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {
        request.getRequestDispatcher(FORM_VIEW).forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        String email = request.getParameter("email");
        String firstName = request.getParameter("firstName");
        String lastName = request.getParameter("lastName");
        User user = new User(email, firstName, lastName);
        request.setAttribute("user", user);

        String view = FORM_VIEW;
        try {
            if (userDAO.insert(user) == 1) {
                view = THANKS_VIEW;
            } else {
                response.setStatus(HttpServletResponse.SC_CONFLICT);
                request.setAttribute("message", "This email address already exists, please enter a different email address.");
            }
        } catch (SQLException e) {
            log("Could not save an email list subscription", e);
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            request.setAttribute("message", "We couldn't save your subscription. Please try again.");
        }

        request.getRequestDispatcher(view).forward(request, response);
    }
}

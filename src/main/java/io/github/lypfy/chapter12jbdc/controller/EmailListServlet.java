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
        String email = readField(request, "email");
        String firstName = readField(request, "firstName");
        String lastName = readField(request, "lastName");
        User user = new User(email, firstName, lastName);
        request.setAttribute("user", user);

        if (email.isEmpty() || firstName.isEmpty() || lastName.isEmpty()) {
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            request.setAttribute("message", "Enter your email address and both names.");
            doGet(request, response);
            return;
        }

        String view = FORM_VIEW;
        try {
            if (userDAO.insert(user) == 1) {
                view = THANKS_VIEW;
            } else {
                response.setStatus(HttpServletResponse.SC_CONFLICT);
                request.setAttribute("message", "This email address is already subscribed.");
            }
        } catch (SQLException e) {
            log("Could not save an email list subscription", e);
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            request.setAttribute("message", "We couldn't save your subscription. Please try again.");
        }

        request.getRequestDispatcher(view).forward(request, response);
    }

    private static String readField(HttpServletRequest request, String name) {
        String value = request.getParameter(name);
        return value == null ? "" : value.strip();
    }
}

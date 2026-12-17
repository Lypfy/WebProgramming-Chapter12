package io.github.lypfy.chapter12jbdc.controller;
import io.github.lypfy.chapter12jbdc.util.MailUtilGmail;

import java.io.IOException;

import io.github.lypfy.chapter12jbdc.dao.UserDAO;
import io.github.lypfy.chapter12jbdc.model.User;
import jakarta.mail.MessagingException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(urlPatterns = {"", "/emailList"})
public class EmailListServlet extends HttpServlet {
    private static final String FORM_VIEW = "/WEB-INF/views/index.jsp";
    private static final String THANKS_VIEW = "/WEB-INF/views/thanks.jsp";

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
            if (UserDAO.emailExists(email)) {
                response.setStatus(HttpServletResponse.SC_CONFLICT);
                request.setAttribute("message", "This email address already exists, please enter a different email address.");
            } else {
                UserDAO.insert(user);

                String to = email;
                String from = "haithang3101@gmail.com";
                String subject = "Welcome to our email list";
                String body = "Dear " + firstName + ",\n\n"
                        + "Thanks for joining our email list. "
                        + "We'll make sure to send "
                        + "you announcements about new products "
                        + "and promotions.\n"
                        + "Have a great day and thanks again!\n\n"
                        + "Kelly Slivkoff\n"
                        + "Mike Murach & Associates";
                boolean isBodyHTML = false;

                try {
                    MailUtilGmail.sendMail(to, from, subject, body, isBodyHTML);
                } catch (MessagingException e) {
                    String errorMessage
                            = "ERROR: Unable to send email. "
                            + "Check Tomcat logs for details.<br>"
                            + "NOTE: You may need to configure your system "
                            + "as described in chapter 14.<br>"
                            + "ERROR MESSAGE: " + e.getMessage();
                    request.setAttribute("errorMessage", errorMessage);
                    this.log(
                            "Unable to send email. \n"
                            + "Here is the email you tried to send: \n"
                            + "=====================================\n"
                            + "TO: " + email + "\n"
                            + "FROM: " + from + "\n"
                            + "SUBJECT: " + subject + "\n\n"
                            + body + "\n\n", e);
                }

                view = THANKS_VIEW;
            }
        } catch (Exception e) {
            log("Could not save an email list subscription", e);
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            request.setAttribute("message", "We couldn't save your subscription. Please try again.");
        }

        request.getRequestDispatcher(view).forward(request, response);
    }
}

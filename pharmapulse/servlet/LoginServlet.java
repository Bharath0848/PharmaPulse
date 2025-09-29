package com.pharmapulse.servlet;


import com.pharmapulse.model.User;
import com.pharmapulse.service.*;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {
    private UserService userService = new UserService();

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String username = request.getParameter("username");
        String password = request.getParameter("password");

        User user = userService.login(username, password);
        if (user != null) {
            HttpSession session = request.getSession();
            session.setAttribute("user", user);
            if ("Admin".equals(user.getRole())) {
                response.sendRedirect("dashboard.html");
            } else {
                response.sendRedirect("dashboard.html"); // Can have different dashboard for pharmacist
            }
        } else {
            response.sendRedirect("login.html?error=invalid");
        }
    }
}

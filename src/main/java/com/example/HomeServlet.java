package com.example;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.http.*;

public class HomeServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        // Verify Authentication
        if (session != null && session.getAttribute("username") != null) {
            request.getRequestDispatcher("/home.html").forward(request, response);
        } else {
            response.sendRedirect("login.html");
        }
    }
}
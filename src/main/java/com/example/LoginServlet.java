package com.example;

import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;

import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;

public class LoginServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String username = request.getParameter("username");
        String password = request.getParameter("password");

        // MongoDB connection
        MongoDatabase db = MongoDBConnection.getDatabase();
        MongoCollection<Document> collection = db.getCollection("users");

        // Find user
        Document user = collection.find(new Document("username", username)).first();

        // Check credentials
        if (user != null && user.getString("password").equals(password)) {

            // Create session (VERY IMPORTANT)
            HttpSession session = request.getSession();
            session.setAttribute("username", username);

            response.sendRedirect("home.html"); // success page

        } else {
            response.sendRedirect("login.html?error=1"); // fail
        }
    }
}
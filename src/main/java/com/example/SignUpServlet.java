package com.example;

import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;

import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;

public class SignUpServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String username = request.getParameter("username");
        String password = request.getParameter("password");

        // MongoDB connection
        MongoDatabase db = MongoDBConnection.getDatabase();
        MongoCollection<Document> collection = db.getCollection("users");

        // Create new user
        Document newUser = new Document("username", username)
                .append("password", password);

        collection.insertOne(newUser);

        response.sendRedirect("login.html");
    }
}
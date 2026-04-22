package com.example;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.http.*;

import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;

public class BookingServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        // Check login
        if (session == null || session.getAttribute("username") == null) {
            response.sendRedirect("login.html");
            return;
        }

        // Get form data
        String name = request.getParameter("fullname");
        String phone = request.getParameter("phone");
        String car = request.getParameter("car");
        String license = request.getParameter("license");
        String date = request.getParameter("date");
        String service = request.getParameter("service");

        // MongoDB connection
        MongoDatabase db = MongoDBConnection.getDatabase();
        MongoCollection<Document> collection = db.getCollection("bookings");

        // Create document
        Document booking = new Document("name", name)
                .append("phone", phone)
                .append("car", car)
                .append("license", license)
                .append("date", date)
                .append("service", service);

        // Insert into MongoDB
        collection.insertOne(booking);

        System.out.println("Booking stored successfully!");

        // Redirect
        response.sendRedirect("Success.html"); 
    }
}
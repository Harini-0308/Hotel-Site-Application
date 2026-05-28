package com.hotel.servlets;

import com.google.gson.Gson;
import com.hotel.config.DBConnection;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;

@WebServlet("/api/customers")
public class CustomerServlet extends HttpServlet {
    private Gson gson = new Gson();

    static class CustomerRequest {
        String name;
        String email;
        String phone;
        String address;
    }

    static class CustomerResponse {
        boolean success;
        String message;
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        PrintWriter out = response.getWriter();
        
        BufferedReader reader = request.getReader();
        CustomerRequest customerData = gson.fromJson(reader, CustomerRequest.class);
        CustomerResponse res = new CustomerResponse();

        String sql = "INSERT INTO customers (name, email, phone, address) VALUES (?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, customerData.name);
            stmt.setString(2, customerData.email);
            stmt.setString(3, customerData.phone);
            stmt.setString(4, customerData.address);
            
            int rowsAffected = stmt.executeUpdate();
            if (rowsAffected > 0) {
                res.success = true;
                res.message = "Customer added successfully!";
            } else {
                res.success = false;
                res.message = "Failed to add customer.";
            }
        } catch (Exception e) {
            res.success = false;
            res.message = "Server error: " + e.getMessage();
        }
        
        out.print(gson.toJson(res));
        out.flush();
    }
}

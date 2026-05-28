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
import java.sql.ResultSet;

@WebServlet("/api/login")
public class LoginServlet extends HttpServlet {
    private Gson gson = new Gson();

    static class LoginRequest { String username; String password; }
    static class LoginResponse { boolean success; String message; String role; }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        PrintWriter out = response.getWriter();
        
        // Read JSON payload
        BufferedReader reader = request.getReader();
        LoginRequest loginData = gson.fromJson(reader, LoginRequest.class);

        LoginResponse res = new LoginResponse();
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement("SELECT role FROM employees WHERE username=? AND password=?")) {
            
            stmt.setString(1, loginData.username);
            stmt.setString(2, loginData.password); // In production, hash passwords!
            
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                res.success = true;
                res.message = "Login successful";
                res.role = rs.getString("role");
            } else {
                res.success = false;
                res.message = "Invalid credentials";
            }
        } catch (Exception e) {
            res.success = false;
            res.message = "Server error: " + e.getMessage();
        }
        
        out.print(gson.toJson(res));
        out.flush();
    }
}

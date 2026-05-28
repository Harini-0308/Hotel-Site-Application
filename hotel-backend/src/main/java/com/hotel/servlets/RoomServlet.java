package com.hotel.servlets;

import com.google.gson.Gson;
import com.hotel.config.DBConnection;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

@WebServlet("/api/rooms")
public class RoomServlet extends HttpServlet {
    private Gson gson = new Gson();

    static class Room {
        int id;
        String roomNumber;
        String roomType;
        double price;
        String status;
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        PrintWriter out = response.getWriter();
        
        List<Room> rooms = new ArrayList<>();
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement("SELECT * FROM rooms")) {
            
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                Room room = new Room();
                room.id = rs.getInt("id");
                room.roomNumber = rs.getString("room_number");
                room.roomType = rs.getString("room_type");
                room.price = rs.getDouble("price");
                room.status = rs.getString("status");
                rooms.add(room);
            }
        } catch (Exception e) {
            response.setStatus(500);
            out.print("{\"error\":\"" + e.getMessage() + "\"}");
            return;
        }
        
        out.print(gson.toJson(rooms));
        out.flush();
    }
}

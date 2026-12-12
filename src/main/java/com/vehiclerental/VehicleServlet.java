package com.vehiclerental;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/VehicleServlet")
public class VehicleServlet extends HttpServlet {

    private String escapeJSON(String value) {
        if (value == null) return "";
        return value.replace("\\", "\\\\")
                    .replace("\"", "\\\"")
                    .replace("\n", "\\n")
                    .replace("\r", "\\r");
    }

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("application/json;charset=UTF-8");

        try (var out = response.getWriter()) {

            try (Connection con = DBConnection.getConnection()) {

                if (con == null) {
                    response.setStatus(500);
                    out.print("{\"error\":\"Database connection failed\"}");
                    return;
                }

                String sql = "SELECT * FROM vehicles";

                try (PreparedStatement ps = con.prepareStatement(sql);
                     ResultSet rs = ps.executeQuery()) {

                    StringBuilder json = new StringBuilder("[");
                    boolean first = true;

                    while (rs.next()) {

                        if (!first) {
                            json.append(",");
                        }

                        first = false;

                        json.append("{")
                            .append("\"id\":").append(rs.getInt("vehicle_id")).append(",")
                            .append("\"name\":\"").append(escapeJSON(rs.getString("vehicle_name"))).append("\",")
                            .append("\"number\":\"").append(escapeJSON(rs.getString("vehicle_number"))).append("\",")
                            .append("\"type\":\"").append(escapeJSON(rs.getString("vehicle_type"))).append("\",")
                            .append("\"price\":").append(rs.getDouble("rent_per_day")).append(",")
                            .append("\"availability\":\"").append(escapeJSON(rs.getString("availability"))).append("\"")
                            .append("}");
                    }

                    json.append("]");
                    out.print(json.toString());
                }

            } catch (Exception e) {
                response.setStatus(500);
                out.print("{\"error\":\"Unable to fetch vehicles\"}");
                e.printStackTrace();
            }
        }
    }
}
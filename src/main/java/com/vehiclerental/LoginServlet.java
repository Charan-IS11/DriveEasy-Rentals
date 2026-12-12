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

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {

@Override
protected void doPost(HttpServletRequest request,
        HttpServletResponse response)
        throws ServletException, IOException {

    response.setContentType("text/html;charset=UTF-8");

    String email = request.getParameter("email");
    String password = request.getParameter("password");

    String sql = "SELECT * FROM customers WHERE email = ? AND password = ?";

    try (Connection con = DBConnection.getConnection()) {

        if (con == null) {
            response.getWriter().println("Database connection failed.");
            return;
        }

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, email);
            ps.setString(2, password);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    request.getSession().setAttribute(
                            "customerId",
                            rs.getInt("customer_id"));

                    request.getSession().setAttribute(
                            "customerName",
                            rs.getString("customer_name"));

                    response.sendRedirect("vehicles.html");

                } else {

                    response.getWriter().println(
                            "Invalid email or password. Please try again.");
                }
            }
        }

    } catch (Exception e) {

        e.printStackTrace();

        response.getWriter().println(
                "Login error. Please try again.");
    }
}

}
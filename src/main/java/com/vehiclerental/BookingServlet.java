package com.vehiclerental;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.time.LocalDate;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/BookingServlet")
public class BookingServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");

        String name = request.getParameter("customer_name");
        String phone = request.getParameter("phone_number");

        try {
            int vehicleId = Integer.parseInt(
                    request.getParameter("vehicle_id"));

            int days = Integer.parseInt(
                    request.getParameter("rental_days"));

            if (name == null || name.trim().isEmpty()
                    || phone == null || phone.trim().isEmpty()) {
                response.getWriter().println("Please enter your name and phone number.");
                return;
            }

            if (days < 1) {
                response.getWriter().println("Invalid rental days.");
                return;
            }

            try (Connection con = DBConnection.getConnection()) {

                if (con == null) {
                    response.getWriter().println("Database connection failed.");
                    return;
                }

                // Get vehicle price
                String vehicleSql =
                        "SELECT rent_per_day FROM vehicles WHERE vehicle_id = ?";

                double price;

                try (PreparedStatement ps =
                        con.prepareStatement(vehicleSql)) {

                    ps.setInt(1, vehicleId);

                    try (ResultSet rs = ps.executeQuery()) {

                        if (!rs.next()) {
                            response.getWriter().println("Vehicle not found.");
                            return;
                        }

                        price = rs.getDouble("rent_per_day");
                    }
                }

                double total = price * days;

                // Find existing customer using phone number
                int customerId = -1;

                String customerSql =
                        "SELECT customer_id FROM customers WHERE phone_number = ?";

                try (PreparedStatement ps =
                        con.prepareStatement(customerSql)) {

                    ps.setString(1, phone);

                    try (ResultSet rs = ps.executeQuery()) {

                        if (rs.next()) {
                            customerId = rs.getInt("customer_id");
                        }
                    }
                }

                // Create customer if not already registered
                if (customerId == -1) {

                    String insertCustomer =
                            "INSERT INTO customers "
                            + "(customer_name, phone_number) VALUES (?, ?)";

                    try (PreparedStatement ps =
                            con.prepareStatement(insertCustomer,
                                    Statement.RETURN_GENERATED_KEYS)) {

                        ps.setString(1, name.trim());
                        ps.setString(2, phone.trim());

                        ps.executeUpdate();

                        try (ResultSet rs = ps.getGeneratedKeys()) {
                            if (rs.next()) {
                                customerId = rs.getInt(1);
                            }
                        }
                    }
                }

                // Save booking
                String bookingSql =
                        "INSERT INTO bookings "
                        + "(customer_id, vehicle_id, rental_days, "
                        + "total_amount, booking_date) "
                        + "VALUES (?, ?, ?, ?, ?)";

                try (PreparedStatement ps =
                        con.prepareStatement(bookingSql)) {

                    ps.setInt(1, customerId);
                    ps.setInt(2, vehicleId);
                    ps.setInt(3, days);
                    ps.setDouble(4, total);
                    ps.setDate(5,
                            java.sql.Date.valueOf(LocalDate.now()));

                    ps.executeUpdate();
                }

                response.getWriter().println(
                        "<html><body style='font-family:Arial;text-align:center;padding:40px;'>");

                response.getWriter().println(
                        "<h1 style='color:green;'>Booking Successful!</h1>");

                response.getWriter().println(
                        "<h3>Thank you, " + escapeHtml(name) + "!</h3>");

                response.getWriter().println(
                        "<p>Phone Number: " + escapeHtml(phone) + "</p>");

                response.getWriter().println(
                        "<p>Rental Days: " + days + "</p>");

                response.getWriter().println(
                        "<h2>Total Amount: ₹" + total + "</h2>");

                response.getWriter().println(
                        "<a href='vehicles.html'>Back to Vehicles</a>");

                response.getWriter().println("</body></html>");
            }

        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println(
                    "Booking failed: " + e.getMessage());
        }
    }

    private String escapeHtml(String value) {
        return value.replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;")
                .replace("'", "&#39;");
    }
}
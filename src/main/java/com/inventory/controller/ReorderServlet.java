package com.inventory.controller;

import com.inventory.util.DBConnection;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;

@WebServlet("/reorder")
public class ReorderServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
                          throws ServletException, IOException {

        int productId = Integer.parseInt(request.getParameter("productId"));
        int quantity = Integer.parseInt(request.getParameter("quantity"));

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(
                 "INSERT INTO reorder_requests " +
                 "(product_id, reorder_quantity, reorder_date, status) " +
                 "VALUES (?, ?, CURDATE(), 'PENDING')")) {

            ps.setInt(1, productId);
            ps.setInt(2, quantity);
            ps.executeUpdate();

            response.sendRedirect("products?reorder=success");

        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}

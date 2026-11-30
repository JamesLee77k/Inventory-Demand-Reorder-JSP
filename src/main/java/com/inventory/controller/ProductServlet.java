package com.inventory.controller;

import com.inventory.dao.ProductDAO;
import com.inventory.model.Product;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/products")
public class ProductServlet extends HttpServlet {

    private ProductDAO dao = new ProductDAO();

    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        try {
            request.setAttribute("products", dao.getAllProducts());
            request.getRequestDispatcher("/products.jsp")
                   .forward(request, response);
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        try {
            Product p = new Product();
            p.setProductName(request.getParameter("productName"));
            p.setCategory(request.getParameter("category"));
            p.setQuantity(Integer.parseInt(request.getParameter("quantity")));
            p.setReorderLevel(Integer.parseInt(request.getParameter("reorderLevel")));
            p.setUnitPrice(Double.parseDouble(request.getParameter("unitPrice")));

            dao.addProduct(p);
            response.sendRedirect("products?success=1");

        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}

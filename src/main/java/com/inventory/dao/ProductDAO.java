package com.inventory.dao;

import com.inventory.model.Product;
import com.inventory.util.DBConnection;
import java.sql.*;
import java.util.*;

public class ProductDAO {

    public boolean addProduct(Product p) throws SQLException {
        String sql = "INSERT INTO products(product_name,category,quantity,reorder_level,unit_price) VALUES(?,?,?,?,?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, p.getProductName());
            ps.setString(2, p.getCategory());
            ps.setInt(3, p.getQuantity());
            ps.setInt(4, p.getReorderLevel());
            ps.setDouble(5, p.getUnitPrice());

            return ps.executeUpdate() > 0;
        }
    }

    public List<Product> getAllProducts() throws SQLException {
        List<Product> products = new ArrayList<>();
        String sql = "SELECT * FROM products ORDER BY product_id DESC";

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                Product p = new Product();
                p.setProductId(rs.getInt("product_id"));
                p.setProductName(rs.getString("product_name"));
                p.setCategory(rs.getString("category"));
                p.setQuantity(rs.getInt("quantity"));
                p.setReorderLevel(rs.getInt("reorder_level"));
                p.setUnitPrice(rs.getDouble("unit_price"));
                products.add(p);
            }
        }
        return products;
    }
}

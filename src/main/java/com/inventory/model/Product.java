package com.inventory.model;

public class Product {
    private int productId;
    private String productName;
    private String category;
    private int quantity;
    private int reorderLevel;
    private double unitPrice;

    public int getProductId() { return productId; }
    public void setProductId(int id) { productId = id; }

    public String getProductName() { return productName; }
    public void setProductName(String name) { productName = name; }

    public String getCategory() { return category; }
    public void setCategory(String value) { category = value; }

    public int getQuantity() { return quantity; }
    public void setQuantity(int value) { quantity = value; }

    public int getReorderLevel() { return reorderLevel; }
    public void setReorderLevel(int value) { reorderLevel = value; }

    public double getUnitPrice() { return unitPrice; }
    public void setUnitPrice(double value) { unitPrice = value; }
}

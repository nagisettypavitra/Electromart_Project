package com.ait.dto;

public class CartResponse {

    private Integer cartId;
    private Integer productId;
    private String productName;
    private double price;
    private int quantity;

    // ✅ ADD THIS
    private String image;

    public Integer getCartId() { return cartId; }
    public void setCartId(Integer cartId) { this.cartId = cartId; }

    public Integer getProductId() { return productId; }
    public void setProductId(Integer productId) { this.productId = productId; }

    public String getProductName() { return productName; }
    public void setProductName(String productName) { this.productName = productName; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }

    // ✅ GETTER + SETTER
    public String getImage() { return image; }
    public void setImage(String image) { this.image = image; }
}   


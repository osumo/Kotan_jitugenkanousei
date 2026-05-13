package com.example.demo.model;

import java.time.LocalDateTime;

public class Inventory {
    private Integer id;
    private Integer userId;
    private Integer productId;
    private LocalDateTime purchasedAt;
    
    // Join data
    private Product product;

    // Getters and Setters
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public Integer getUserId() { return userId; }
    public void setUserId(Integer userId) { this.userId = userId; }
    public Integer getProductId() { return productId; }
    public void setProductId(Integer productId) { this.productId = productId; }
    public LocalDateTime getPurchasedAt() { return purchasedAt; }
    public void setPurchasedAt(LocalDateTime purchasedAt) { this.purchasedAt = purchasedAt; }
    public Product getProduct() { return product; }
    public void setProduct(Product product) { this.product = product; }
}

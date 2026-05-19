package com.zerohunger.dto;

import java.time.LocalDateTime;

public class FoodResponse {
    private Long id;
    private String donorName;
    private String foodName;
    private String quantity;
    private LocalDateTime expiryTime;
    private String status;
    private String imageUrl;
    private String location;

    public FoodResponse(Long id, String donorName, String foodName, String quantity, LocalDateTime expiryTime, String status, String imageUrl, String location) {
        this.id = id;
        this.donorName = donorName;
        this.foodName = foodName;
        this.quantity = quantity;
        this.expiryTime = expiryTime;
        this.status = status;
        this.imageUrl = imageUrl;
        this.location = location;
    }

    public Long getId() {
        return id;
    }

    public String getDonorName() {
        return donorName;
    }

    public String getFoodName() {
        return foodName;
    }

    public String getQuantity() {
        return quantity;
    }

    public LocalDateTime getExpiryTime() {
        return expiryTime;
    }

    public String getStatus() {
        return status;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public String getLocation() {
        return location;
    }
}

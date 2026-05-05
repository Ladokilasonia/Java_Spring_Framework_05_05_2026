package com.lado.htpProject.dtos;

public class ProductStats {
    private String category;
    private Double averagePrice;

    // კონსტრუქტორი აუცილებელია DTO პროექციისთვის
    public ProductStats(String category, Double averagePrice) {
        this.category = category;
        this.averagePrice = averagePrice;
    }

    // Getter-ები
    public String getCategory() { return category; }
    public Double getAveragePrice() { return averagePrice; }
}

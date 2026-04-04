package com.hotelmanagement.dto;

import com.hotelmanagement.entity.UtilityPrice;

public class UtilityPriceDTO {
    private Integer utilityId;
    private String utilityName;
    private double price;
    private String utilityDescription;

    public UtilityPriceDTO() {}

    public UtilityPriceDTO(Integer utilityId, String utilityName, double price, String utilityDescription) {
        this.utilityId = utilityId;
        this.utilityName = utilityName;
        this.price = price;
        this.utilityDescription = utilityDescription;
    }

    public static UtilityPriceDTO fromEntity(UtilityPrice sp) {
        return new UtilityPriceDTO(sp.getUtilityId(), sp.getUtilityName(), sp.getPrice(), sp.getUtilityDescription());
    }

    public UtilityPrice toEntity() {
        return new UtilityPrice(this.utilityId, this.utilityName, this.price, this.utilityDescription);
    }

    public Integer getUtilityId() {
        return utilityId;
    }

    public String getUtilityName() {
        return utilityName;
    }

    public double getPrice() {
        return price;
    }

    public void setUtilityId(Integer utilityId) {
        this.utilityId = utilityId;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void setUtilityName(String utilityName) {
        this.utilityName = utilityName;
    }
}
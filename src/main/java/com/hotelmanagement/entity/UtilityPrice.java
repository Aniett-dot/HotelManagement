package com.hotelmanagement.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "utility_prices")
public class UtilityPrice {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "utility_id")
    private Integer utilityId;
    @Column(name = "utility_name")
    private String utilityName;
    private Double price;
    @Column(name = "utility_description")
    private String utilityDescription;

    public UtilityPrice() {
    }

    public UtilityPrice(Integer utilityId, String utilityName, Double price, String utilityDescription) {
        this.utilityId = utilityId;
        this.utilityName = utilityName;
        this.price = price;
        this.utilityDescription = utilityDescription;
    }

    public Integer getUtilityId() {
        return utilityId;
    }

    public String getUtilityDescription() {
        return utilityDescription;
    }

    public void setUtilityDescription(String utilityDescription) {
        this.utilityDescription = utilityDescription;
    }

    public void setUtilityId(Integer utilityId) {
        this.utilityId = utilityId;
    }

    public String getUtilityName() {
        return utilityName;
    }

    public void setUtilityName(String utilityName) {
        this.utilityName = utilityName;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }
}

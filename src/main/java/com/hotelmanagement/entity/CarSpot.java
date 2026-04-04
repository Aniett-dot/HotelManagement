package com.hotelmanagement.entity;
import jakarta.persistence.*;

@Entity
@Table(name = "carspots")
public class CarSpot {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "spot_id")
    private Integer spotId;
    private Double price;

    public CarSpot() {}

    public CarSpot(Integer spotId, Double price) {
        this.spotId = spotId;
        this.price = price;
    }

    public Integer getSpotId() {
        return spotId;
    }

    public void setSpotId(Integer spotId) {
        this.spotId = spotId;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }
}

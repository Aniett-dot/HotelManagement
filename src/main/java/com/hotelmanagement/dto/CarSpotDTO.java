package com.hotelmanagement.dto;

import com.hotelmanagement.entity.CarSpot;

public class CarSpotDTO {
    private Integer spotId;
    private double price;

    public CarSpotDTO(){}
    public CarSpotDTO(Integer spotId,double price){
        this.spotId = spotId;
        this.price = price;
    }
    public static CarSpotDTO fromCarSpot (CarSpot c){
        return new CarSpotDTO(c.getSpotId(),c.getPrice());
    }
    public CarSpot toEntity(){
        return new CarSpot(spotId,price);
    }

    public Integer getSpotId() {
        return spotId;
    }

    public void setSpotId(Integer spotId) {
        this.spotId = spotId;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }
}

package com.hotelmanagement.dto;

import com.hotelmanagement.entity.CarSpot;
import com.hotelmanagement.entity.Parking;
import com.hotelmanagement.entity.Reservation;

public class ParkingDTO {
    private Integer parkingId;
    private Integer carSpotId;
    private Integer reservationId;
    private String carModel;
    private String plateNumber;

    public ParkingDTO(){}
    public ParkingDTO(Integer parkingId, Integer carSpotId, Integer reservationId, String carModel, String plateNumber) {
        this.parkingId = parkingId;
        this.carSpotId = carSpotId;
        this.reservationId = reservationId;
        this.carModel = carModel;
        this.plateNumber = plateNumber;
    }

    public static ParkingDTO fromParking(Parking p){
        return new ParkingDTO(p.getParkingId(),p.getCarSpot().getSpotId(),
                p.getReservation().getResId(),p.getCarModel(),p.getPlateNumber());
    }
    public Parking toEntity(){
        return new Parking (parkingId,new CarSpot(carSpotId,null),
                new Reservation(reservationId,null,null,null,null,null)
                ,carModel,plateNumber);
    }

    public Integer getParkingId() {
        return parkingId;
    }

    public void setParkingId(Integer parkingId) {
        this.parkingId = parkingId;
    }

    public Integer getCarSpotId() {
        return carSpotId;
    }

    public void setCarSpotId(Integer carSpotId) {
        this.carSpotId = carSpotId;
    }

    public Integer getReservationId() {
        return reservationId;
    }

    public void setReservationId(Integer reservationId) {
        this.reservationId = reservationId;
    }

    public String getCarModel() {
        return carModel;
    }

    public void setCarModel(String carModel) {
        this.carModel = carModel;
    }

    public String getPlateNumber() {
        return plateNumber;
    }

    public void setPlateNumber(String plateNumber) {
        this.plateNumber = plateNumber;
    }
}

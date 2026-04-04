package com.hotelmanagement.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "parking")
public class Parking {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "parking_id")
    private Integer parkingId;
    @ManyToOne
    @JoinColumn(name = "spot_id")
    private CarSpot carSpot;
    @ManyToOne
    @JoinColumn(name = "res_id")
    private Reservation reservation;
    @Column(name = "car_model")
    private String carModel;
    @Column(name = "plate_number")
    private String plateNumber;

    public Parking() {}

    public Parking(Integer parkingId, CarSpot carSpot, Reservation reservation, String carModel, String plateNumber) {
        this.parkingId = parkingId;
        this.carSpot = carSpot;
        this.reservation = reservation;
        this.carModel = carModel;
        this.plateNumber = plateNumber;
    }

    public Integer getParkingId() {
        return parkingId;
    }

    public void setParkingId(Integer parkingId) {
        this.parkingId = parkingId;
    }

    public CarSpot getCarSpot() {
        return carSpot;
    }

    public void setCarSpot(CarSpot carSpot) {
        this.carSpot = carSpot;
    }

    public Reservation getReservation() {
        return reservation;
    }

    public void setReservation(Reservation reservation) {
        this.reservation = reservation;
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

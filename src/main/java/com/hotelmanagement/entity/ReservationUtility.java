package com.hotelmanagement.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "reservation_utilities")
public class ReservationUtility {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name= "res_uti_id")
    private Integer resUtiId;
    @ManyToOne
    @JoinColumn(name = "utility_id")
    private UtilityPrice utilityPrice;
    @ManyToOne
    @JoinColumn(name= "res_id")
    private Reservation reservation;

    public ReservationUtility(){}

    public ReservationUtility(Integer resSerId, UtilityPrice utilityPrice,
                              Reservation reservation) {
        this.resUtiId = resSerId;
        this.utilityPrice = utilityPrice;
        this.reservation = reservation;
    }

    public Integer getResUtiId() {
        return resUtiId;
    }

    public void setResUtiId(Integer resUtiId) {
        this.resUtiId = resUtiId;
    }

    public UtilityPrice getUtilityPrice() {
        return utilityPrice;
    }

    public void setUtilityPrice(UtilityPrice utilityPrice) {
        this.utilityPrice = utilityPrice;
    }

    public Reservation getReservation() {
        return reservation;
    }

    public void setReservation(Reservation reservation) {
        this.reservation = reservation;
    }
}

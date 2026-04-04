package com.hotelmanagement.dto;

import com.hotelmanagement.entity.Reservation;
import com.hotelmanagement.entity.ReservationOrder;
import com.hotelmanagement.entity.Room;

import java.time.LocalDate;

public class ReservationDTO {
    private Integer resId;
    private Integer resOrderId;
    private Integer roomNumber;
    private LocalDate checkInDate;
    private LocalDate checkOutDate;
    private Double price;

    public ReservationDTO() {}

    public ReservationDTO(Integer resId, Integer resOrderId, Integer roomNumber, LocalDate checkInDate, LocalDate checkOutDate, Double price) {
        this.resId = resId;
        this.resOrderId = resOrderId;
        this.roomNumber = roomNumber;
        this.checkInDate = checkInDate;
        this.checkOutDate = checkOutDate;
        this.price = price;
    }

    public static ReservationDTO fromEntity(Reservation r) {
        Integer orderId = (r.getReservationOrder() != null) ? r.getReservationOrder().getResOrderId() : null;
        return new ReservationDTO(r.getResId(), orderId, r.getRoom().getRoomNumber(), r.getCheckInDate(), r.getCheckOutDate(), r.getPrice());
    }

    public Reservation toEntity() {
        Reservation r = new Reservation();
        r.setResId(this.resId);
        r.setCheckInDate(this.checkInDate);
        r.setCheckOutDate(this.checkOutDate);
        r.setPrice(this.price);

        if (this.resOrderId != null) {
            ReservationOrder ro = new ReservationOrder();
            ro.setResOrderId(this.resOrderId);
            r.setReservationOrder(ro);
        }
        if (this.roomNumber != null) {
            Room room = new Room();
            room.setRoomNumber(roomNumber);
            r.setRoom(room);
        }
        return r;
    }

    public Integer getResId() {
        return resId;
    }

    public Integer getResOrderId() {
        return resOrderId;
    }

    public Integer getRoomNumber() {
        return roomNumber;
    }

    public LocalDate getCheckInDate() {
        return checkInDate;
    }

    public LocalDate getCheckOutDate() {
        return checkOutDate;
    }

    public double getPrice() {
        return price;
    }

    public void setResId(Integer resId) {
        this.resId = resId;
    }

    public void setResOrderId(Integer resOrderId) {
        this.resOrderId = resOrderId;
    }

    public void setCheckInDate(LocalDate checkInDate) {
        this.checkInDate = checkInDate;
    }

    public void setCheckOutDate(LocalDate checkOutDate) {
        this.checkOutDate = checkOutDate;
    }

    public void setPrice(Double price) {
        this.price = price;
    }
}
package com.hotelmanagement.dto;

import com.hotelmanagement.entity.Reservation;
import com.hotelmanagement.entity.ReservationUtility;
import com.hotelmanagement.entity.UtilityPrice;

public class ReservationUtilityDTO {
private Integer resUtiId;
private Integer utilityId;
private Integer resId;

public ReservationUtilityDTO(){}

    public ReservationUtilityDTO(Integer resUtiId, Integer utilityId, Integer resId) {
        this.resUtiId = resUtiId;
        this.utilityId = utilityId;
        this.resId = resId;
    }
    public static ReservationUtilityDTO fromEntity(ReservationUtility rs){
        return new ReservationUtilityDTO(rs.getResUtiId(),rs.getUtilityPrice().getUtilityId(),rs.getReservation().getResId());
    }

    public ReservationUtility toReservationUtility() {
        return new ReservationUtility(resUtiId, new UtilityPrice(utilityId, null,null, null),
                new Reservation(resId,null,null, null,null,null));
    }

    public Integer getResUtiId() {
        return resUtiId;
    }

    public void setResSerId(Integer resUtiId) {
        this.resUtiId = resUtiId;
    }

    public Integer getUtilityId() {
        return utilityId;
    }

    public void setUtilityId(Integer utilityId) {
        this.utilityId = utilityId;
    }

    public Integer getResId() {
        return resId;
    }

    public void setResId(Integer resId) {
        this.resId = resId;
    }

}

package com.hotelmanagement.dto;

import com.hotelmanagement.entity.Occupancy;
import com.hotelmanagement.entity.Reservation;

public class OccupancyDTO {
    private Integer occId;
    private Integer resId;
    private String firstName;
    private String lastName;
    private String docNumber;

    public OccupancyDTO(){}

    public OccupancyDTO(Integer occId, Integer resId, String firstName,
                        String lastName, String docNumber) {
        this.occId = occId;
        this.resId = resId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.docNumber = docNumber;
    }

    public static OccupancyDTO fromEntity (Occupancy o){
        return new OccupancyDTO(o.getOccId(), o.getReservation().getResId(), o.getFirstName(), o.getLastName(), o.getDocNumber());
    }

    public Occupancy toEntity(){
        return new Occupancy(occId, new Reservation(resId, null,null, null, null, null),
                firstName, lastName, docNumber);
    }

    public Integer getOccId() {
        return occId;
    }

    public void setOccId(Integer occId) {
        this.occId = occId;
    }

    public Integer getResId() {
        return resId;
    }

    public void setResId(Integer resId) {
        this.resId = resId;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getDocNumber() {
        return docNumber;
    }

    public void setDocNumber(String docNumber) {
        this.docNumber = docNumber;
    }
}

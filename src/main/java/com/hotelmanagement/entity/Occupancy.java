package com.hotelmanagement.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "occupancies")
public class Occupancy {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name= "occ_id")
    private Integer occId;
    @ManyToOne
    @JoinColumn(name ="res_id")
    private Reservation reservation;
    @Column(name = "first_name")
    private String firstName;
    @Column(name= "last_name")
    private String lastName;
    @Column(name = "document_number")
    private String docNumber;

    public Occupancy(){}

    public Occupancy(Integer occId, Reservation reservation, String firstName, String lastName, String docNumber) {
        this.occId = occId;
        this.reservation = reservation;
        this.firstName = firstName;
        this.lastName = lastName;
        this.docNumber = docNumber;
    }

    public Integer getOccId() {
        return occId;
    }

    public void setOccId(Integer occId) {
        this.occId = occId;
    }

    public Reservation getReservation() {
        return reservation;
    }

    public void setReservation(Reservation reservation) {
        this.reservation = reservation;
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

package com.hotelmanagement.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "rooms")
public class Room {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "room_number")
    private Integer roomNumber;

    @Column(name = "description")
    private String description;

    @Column(name = "capacity")
    private Integer capacity;

    @Column(name = "room_floor")
    private Integer roomFloor;

    @Column(name = "private_bathroom")
    private Boolean privateBathroom;

    @Column(columnDefinition = "NUMERIC", name = "price_per_night")
    private Double pricePerNight;

    private String image;

    public Room(){}

    public Room(Integer roomNumber, String description, Integer capacity, Integer roomFloor, Boolean privateBathroom,
                Double pricePerNight, String image) {
        this.roomNumber = roomNumber;
        this.description = description;
        this.capacity = capacity;
        this.roomFloor = roomFloor;
        this.privateBathroom = privateBathroom;
        this.pricePerNight = pricePerNight;
    }

    public Integer getRoomNumber() { return roomNumber; }
    public void setRoomNumber(Integer roomNumber) { this.roomNumber = roomNumber; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public Integer getCapacity() { return capacity; }
    public void setCapacity(Integer capacity) { this.capacity = capacity; }
    public Integer getRoomFloor() { return roomFloor; }
    public void setRoomFloor(Integer roomFloor) { this.roomFloor = roomFloor; }
    public Boolean getPrivateBathroom() { return privateBathroom; }
    public void setPrivateBathroom(Boolean privateBathroom) { this.privateBathroom = privateBathroom; }
    public Double getPricePerNight() { return pricePerNight; }
    public void setPricePerNight(Double pricePerNight) { this.pricePerNight = pricePerNight; }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }
}
package com.hotelmanagement.dto;

import com.hotelmanagement.entity.Room;

public class RoomDTO {
    private Integer roomNumber;
    private String description;
    private Integer capacity;
    private Integer roomFloor;
    private Boolean privateBathroom;
    private Double pricePerNight;
    private String image;

    public RoomDTO(){}

    public RoomDTO(Integer roomNumber, String description,
                   Integer capacity, Integer roomFloor,
                   Boolean privateBathroom, Double pricePerNight, String image) {
        this.roomNumber = roomNumber;
        this.description = description;
        this.capacity = capacity;
        this.roomFloor = roomFloor;
        this.privateBathroom = privateBathroom;
        this.pricePerNight = pricePerNight;
        this.image = image;
    }
    public static RoomDTO fromEntity (Room r){
        return new RoomDTO(r.getRoomNumber(), r.getDescription(), r.getCapacity(),
                r.getRoomFloor(), r.getPrivateBathroom(), r.getPricePerNight(), r.getImage());
    }
    public Room toEntity (){
        return new Room(roomNumber, description, capacity,
                roomFloor, privateBathroom, pricePerNight, image);
    }

    public Integer getRoomNumber() {
        return roomNumber;
    }

    public void setRoomNumber(Integer roomNumber) {
        this.roomNumber = roomNumber;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Integer getCapacity() {
        return capacity;
    }

    public void setCapacity(Integer capacity) {
        this.capacity = capacity;
    }

    public Integer getRoomFloor() {
        return roomFloor;
    }

    public void setRoomFloor(Integer roomFloor) {
        this.roomFloor = roomFloor;
    }

    public Boolean getPrivateBathroom() {
        return privateBathroom;
    }

    public void setPrivateBathroom(Boolean privateBathroom) {
        this.privateBathroom = privateBathroom;
    }

    public Double getPricePerNight() {
        return pricePerNight;
    }

    public void setPricePerNight(Double pricePerNight) {
        this.pricePerNight = pricePerNight;
    }

    public String getImage() {
        return image;
    }
}

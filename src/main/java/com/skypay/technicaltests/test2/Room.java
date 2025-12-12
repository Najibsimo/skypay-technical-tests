package com.skypay.technicaltests.test2;

public class Room {
    private final int roomNumber;
    private RoomType type;
    private int pricePerNight;

    public Room(int roomNumber, RoomType type, int pricePerNight) {
        if (type == null) throw new IllegalArgumentException("type null");
        if (pricePerNight <= 0) throw new IllegalArgumentException("price must be >0");
        this.roomNumber = roomNumber;
        this.type = type;
        this.pricePerNight = pricePerNight;
    }

    public int getRoomNumber() { return roomNumber; }
    public RoomType getType() { return type; }
    public int getPricePerNight() { return pricePerNight; }

    public void setType(RoomType type) {
        if (type == null) throw new IllegalArgumentException("type null");
        this.type = type;
    }

    public void setPricePerNight(int pricePerNight) {
        if (pricePerNight <= 0) throw new IllegalArgumentException("price must be >0");
        this.pricePerNight = pricePerNight;
    }

    @Override
    public String toString() {
        return "Room{" +
                "roomNumber=" + roomNumber +
                ", type=" + type +
                ", pricePerNight=" + pricePerNight +
                '}';
    }
}
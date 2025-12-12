package com.skypay.technicaltests.test2;


import java.time.LocalDate;

public class Booking {
    private final int userId;
    private final int roomNumber;
    private final RoomType bookedRoomType;
    private final int bookedPricePerNight;
    private final LocalDate checkIn;
    private final LocalDate checkOut;
    private final int nights;
    private final int totalPrice;
    private final int userBalanceAfterBooking;

    public Booking(int userId, int roomNumber, RoomType bookedRoomType, int bookedPricePerNight,
                   LocalDate checkIn, LocalDate checkOut, int nights, int totalPrice, int userBalanceAfterBooking) {
        this.userId = userId;
        this.roomNumber = roomNumber;
        this.bookedRoomType = bookedRoomType;
        this.bookedPricePerNight = bookedPricePerNight;
        this.checkIn = checkIn;
        this.checkOut = checkOut;
        this.nights = nights;
        this.totalPrice = totalPrice;
        this.userBalanceAfterBooking = userBalanceAfterBooking;
    }

    public int getRoomNumber() { return roomNumber; }
    public LocalDate getCheckIn() { return checkIn; }
    public LocalDate getCheckOut() { return checkOut; }

    @Override
    public String toString() {
        return String.format("Booking{userId=%d, room=%d, type=%s, price/night=%d, checkIn=%s, checkOut=%s, nights=%d, total=%d, userBalanceAfter=%d}",
                userId, roomNumber, bookedRoomType, bookedPricePerNight, checkIn, checkOut, nights, totalPrice, userBalanceAfterBooking);
    }
    }


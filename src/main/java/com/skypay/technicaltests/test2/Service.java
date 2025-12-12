package com.skypay.technicaltests.test2;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Service {
    ArrayList<Room> rooms = new ArrayList<>();
    ArrayList<User> users = new ArrayList<>();
    ArrayList<Booking> bookings = new ArrayList<>();


    void setRoom(int roomNumber, RoomType roomType, int roomPricePerNight) {
        if (roomType == null) throw new IllegalArgumentException("roomType null");
        if (roomPricePerNight <= 0) throw new IllegalArgumentException("price must be >0");

        Room found = findRoom(roomNumber);
        if (found == null) {
            Room r = new Room(roomNumber, roomType, roomPricePerNight);
            rooms.add(r);
        } else {
            found.setType(roomType);
            found.setPricePerNight(roomPricePerNight);
        }
    }

    void setUser(int userId, int balance) {
        if (balance < 0) throw new IllegalArgumentException("balance negative");
        User found = findUser(userId);
        if (found == null) {
            users.add(new User(userId, balance));
        } else {
            int current = found.getBalance();
            if (balance > current) {
                int delta = balance - current;
                users.remove(found);
                users.add(new User(userId, balance));
            } else if (balance < current) {
                users.remove(found);
                users.add(new User(userId, balance));
            }
        }
    }

    void bookRoom(int userId, int roomNumber, LocalDate checkIn, LocalDate checkOut) {
        if (checkIn == null || checkOut == null) throw new IllegalArgumentException("dates null");
        if (!checkIn.isBefore(checkOut)) throw new IllegalArgumentException("checkIn must be before checkOut");

        User user = findUser(userId);
        if (user == null) throw new IllegalArgumentException("user not found: " + userId);
        Room room = findRoom(roomNumber);
        if (room == null) throw new IllegalArgumentException("room not found: " + roomNumber);

        int nights = (int) ChronoUnit.DAYS.between(checkIn, checkOut);
        if (nights <= 0) throw new IllegalArgumentException("nights must be >0");

        for (Booking b : bookings) {
            if (b.getRoomNumber() == roomNumber) {
                if (checkIn.isBefore(b.getCheckOut()) && checkOut.isAfter(b.getCheckIn())) {
                    throw new IllegalArgumentException("room not available for the period");
                }
            }
        }

        int totalPrice = nights * room.getPricePerNight();
        if (user.getBalance() < totalPrice) {
            throw new IllegalArgumentException("user does not have enough balance");
        }

        user.debit(totalPrice);

        Booking booking = new Booking(
                userId,
                roomNumber,
                room.getType(),
                room.getPricePerNight(),
                checkIn,
                checkOut,
                nights,
                totalPrice,
                user.getBalance()
        );
        bookings.add(booking);
    }

    void printAll() {
        System.out.println("=== ROOMS (latest -> oldest) ===");
        List<Room> revRooms = new ArrayList<>(rooms);
        Collections.reverse(revRooms);
        for (Room r : revRooms) {
            System.out.println(r);
        }

        System.out.println("=== BOOKINGS (latest -> oldest) ===");
        List<Booking> revBookings = new ArrayList<>(bookings);
        Collections.reverse(revBookings);
        for (Booking b : revBookings) {
            System.out.println(b);
        }
    }

    void printAllUsers() {
        System.out.println("=== USERS (latest -> oldest) ===");
        List<User> rev = new ArrayList<>(users);
        Collections.reverse(rev);
        for (User u : rev) {
            System.out.println(u);
        }
    }

    private Room findRoom(int roomNumber) {
        for (Room r : rooms) if (r.getRoomNumber() == roomNumber) return r;
        return null;
    }

    private User findUser(int userId) {
        for (User u : users) if (u.getUserId() == userId) return u;
        return null;
    }
}
package com.skypay.technicaltests.test2;

import java.time.LocalDate;

public class HotelMain {
    public static void main(String[] args) {
        Service s = new Service();

        s.setRoom(1, RoomType.STANDARD, 1000);
        s.setRoom(2, RoomType.JUNIOR, 2000);
        s.setRoom(3, RoomType.SUITE, 3000);

        s.setUser(1, 5000);
        s.setUser(2, 10000);

        try {
            s.bookRoom(1, 2, LocalDate.of(2026,6,30), LocalDate.of(2026,7,7));
            System.out.println("Booking 1 successful");
        } catch(Exception e) { System.out.println("Booking 1 failed: " + e.getMessage()); }

        try {
            s.bookRoom(1, 2, LocalDate.of(2026,7,7), LocalDate.of(2026,6,30));
            System.out.println("Booking 2 successful");
        } catch(Exception e) { System.out.println("Booking 2 failed: " + e.getMessage()); }

        try {
            s.bookRoom(1, 1, LocalDate.of(2026,7,7), LocalDate.of(2026,7,8));
            System.out.println("Booking 3 successful");
        } catch(Exception e) { System.out.println("Booking 3 failed: " + e.getMessage()); }

        try {
            s.bookRoom(2, 1, LocalDate.of(2026,7,7), LocalDate.of(2026,7,9));
            System.out.println("Booking 4 successful");
        } catch(Exception e) { System.out.println("Booking 4 failed: " + e.getMessage()); }

        try {
            s.bookRoom(2, 3, LocalDate.of(2026,7,7), LocalDate.of(2026,7,8));
            System.out.println("Booking 5 successful");
        } catch(Exception e) { System.out.println("Booking 5 failed: " + e.getMessage()); }

        s.setRoom(1, RoomType.SUITE, 10000);

        System.out.println("\n--- printAll() ---");
        s.printAll();

        System.out.println("\n--- printAllUsers() ---");
        s.printAllUsers();
    }
}

package com.example.evcharge;

import java.util.ArrayList;
import java.util.List;

public class BookingManager {

    public static List<Booking> bookings = new ArrayList<>();

    public static void addBooking(Booking booking) {
        bookings.add(booking);
    }

    public static List<Booking> getBookings() {
        return bookings;
    }
}

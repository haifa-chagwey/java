package com.haifachagwey.booking;

import java.util.Date;
import java.util.UUID;

public class BookingDAO {

    private static Booking[] bookings;


    public static Booking[] getBookings() {
        return bookings;
    }
}

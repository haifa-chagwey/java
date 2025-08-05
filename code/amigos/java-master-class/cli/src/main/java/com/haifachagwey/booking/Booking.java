package com.haifachagwey.booking;

import com.haifachagwey.car.Car;
import com.haifachagwey.user.User;

import java.util.Date;
import java.util.UUID;

public class Booking {

    private UUID id;
    private Car car;
    private User user;
    private Date bookingDate;
    private boolean isCancelled;

    public Booking(UUID id, Car car, User user, Date bookingDate, boolean isCancelled) {
        this.id = id;
        this.car = car;
        this.user = user;
        this.bookingDate = bookingDate;
        this.isCancelled = isCancelled;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public Car getCar() {
        return car;
    }

    public void setCar(Car car) {
        this.car = car;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Date getBookingDate() {
        return bookingDate;
    }

    public void setBookingDate(Date bookingDate) {
        this.bookingDate = bookingDate;
    }

    public boolean isCancelled() {
        return isCancelled;
    }

    public void setCancelled(boolean isCancelled) {
        this.isCancelled = isCancelled;
    }


    @Override
    public String toString() {
        return "Booking{" +
                "id=" + id +
                ", car=" + car +
                ", user=" + user +
                ", bookingDate=" + bookingDate +
                ", isCancelled=" + isCancelled +
                '}';
    }
}

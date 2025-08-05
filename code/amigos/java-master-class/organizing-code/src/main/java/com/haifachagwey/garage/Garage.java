package com.haifachagwey.garage;

import com.haifachagwey.car.Car;

public class Garage {

    private Car[] cars;
    private int capacity;

    public Garage(int capacity, Car[] cars) {
        this.capacity = capacity;
        this.cars = cars;
    }
    public int getCapacity() {
        return capacity;
    }
    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }
    public Car[] getCars() {
        return cars;
    }
    public void setCars(Car[] cars) {
        this.cars = cars;
    }
}

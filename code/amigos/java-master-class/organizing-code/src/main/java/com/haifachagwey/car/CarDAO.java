package com.haifachagwey.car;

public class CarDAO {

    private static Car[] cars;
    private int nextAvailableSlot = 0;
    private static final int CAPACITY = 5;

    static {
        cars = new Car[CAPACITY];
    }
    public void saveCar(Car car) {
        if (nextAvailableSlot + 1 > CAPACITY) {
//            Grow DB
        }
        cars[nextAvailableSlot] = car;
        nextAvailableSlot++; // Or ++nextAvailableSlot
    }

    public Car[] getAllCars() {
        return cars;
    }
}

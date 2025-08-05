package com.haifachagwey.car;

public class CarDAO {

    private static Car[] cars;

    static {
        cars = new Car[]{
                new Car(123, 100, "Toyota", false),
                new Car(456, 200, "Tesla", true),
        };
    }

    public static Car[] getCars() {
        return cars;
    }
}

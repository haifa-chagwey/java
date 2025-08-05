package com.haifachagwey;

import com.haifachagwey.car.Car;
import com.haifachagwey.car.CarService;

import java.math.BigDecimal;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {

//        Connection to the service
        CarService carService = new CarService();

        Car car = new Car("1234", BigDecimal.TEN);

        carService.registerNewCar(car);
        System.out.println(Arrays.toString(carService.getAllCars()));


//

    }
}
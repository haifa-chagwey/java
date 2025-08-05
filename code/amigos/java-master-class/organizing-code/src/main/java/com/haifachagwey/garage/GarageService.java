package com.haifachagwey.garage;

import com.haifachagwey.car.Car;

public class GarageService {

    public Boolean addCarToGarage(Car car, Garage garage) {
        int count = 0;
        for (Car c : garage.getCars()) {
            if (c != null) {
                count++;
            }
        }
        if (count >= garage.getCapacity()) {
            return false;
        }
//        Add the car to the garage
        return true;
    }
}

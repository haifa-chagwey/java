package com.haifachagwey.car;

public class CarService {

//    Connecting the service to the DAO
//    private CarDAO carDAO = new CarDAO();
//    Or
    private CarDAO carDAO;

    public CarService() {
        this.carDAO = new CarDAO();
    }
//    These are not good approaches

    public int registerNewCar(Car car) {
//        Check if the car is not null
//        Check if the registration number is valid
//        Check if the registration number is unique
//        Check if price > 0
        carDAO.saveCar(car);
        return 1;
    }

    public Car[] getAllCars() {
        return carDAO.getAllCars();
    }
}

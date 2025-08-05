package com.haifachagwey.car;

import java.math.BigDecimal;

public class Car {

    private String registrationNumber;
    private BigDecimal price;

    public Car(String registrationNumber, BigDecimal price) {
        this.registrationNumber = registrationNumber;
        this.price = price;
    }

    public String getRegistrationNumber() {
        return registrationNumber;
    }
    public void setRegistrationNumber(String registrationNumber) {
        this.registrationNumber = registrationNumber;
    }
    public BigDecimal getPrice() {
        return price;
    }
    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    @Override
    public String toString() {
        return "Car{" +
                "registrationNumber='" + registrationNumber + '\'' +
                ", price=" + price +
                '}';
    }
}

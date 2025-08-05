package com.haifachagwey.functionalinterfaces;

import java.util.function.BiConsumer;

public class _BiConsumer {

    static void greetCustomer(Customer customer, boolean showPhoneNumber) {
        System.out.println("Hello " + customer.name + ", thanks for registering phone number " + (showPhoneNumber ? customer.phoneNumber : "*********"));
    }

    public static void main(String[] args) {

        greetCustomer(new Customer("Maria", "9999999999"), false);

        BiConsumer<Customer, Boolean> greetCustomerConsumer = (customer, showPhoneNumber) ->  System.out.println("Hello " + customer.name + ", thanks for registering phone number " + (showPhoneNumber ? customer.phoneNumber : "*********"));
        greetCustomerConsumer.accept(new Customer("Maria", "9999999999"), false);

    }

    static class Customer {
        private final String name;
        private final String phoneNumber;

        Customer(String name, String phoneNumber) {
            this.name = name;
            this.phoneNumber = phoneNumber;
        }

        @Override
        public String toString() {
            return "Customer{" +
                    "name='" + name + '\'' +
                    ", phoneNumber='" + phoneNumber + '\'' +
                    '}';
        }
    }

}

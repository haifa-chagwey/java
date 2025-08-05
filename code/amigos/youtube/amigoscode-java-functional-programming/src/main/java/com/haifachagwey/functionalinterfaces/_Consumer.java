package com.haifachagwey.functionalinterfaces;


import java.util.function.Consumer;

public class _Consumer {

//    **** Consumer ****
//    Consumer<T> Represents an operation that accepts a single input argument and returns no result.

    static void greetCustomer(Customer customer) {
        System.out.println("Hello " + customer.name + ", thanks for registering phone number " + customer.phoneNumber);
    }

    public static void main(String[] args) {

//    Instead of this code we can create an implementation of the Consumer interface using a lambda expression (or an anonymous class)
        greetCustomer(new Customer("Maria", "9999999999"));

        Consumer<Customer> greetCustomerConsumer = (customer) ->  System.out.println("Hello " + customer.name + ", thanks for registering phone number " + customer.phoneNumber);
        greetCustomerConsumer.accept(new Customer("Maria", "9999999999"));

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

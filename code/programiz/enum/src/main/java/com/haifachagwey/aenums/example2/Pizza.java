package com.haifachagwey.aenums.example2;

public class Pizza {

    Size pizzaSize;

    public Pizza(Size pizzaSize) {
        this.pizzaSize = pizzaSize;
    }

    public void orderPizza() {
        switch(this.pizzaSize) {
            case SMALL:
                System.out.println("I ordered a small size pizza.");
                break;
            case MEDIUM:
                System.out.println("I ordered a medium size pizza.");
                break;
            case LARGE:
                System.out.println("I ordered a large size pizza");
                break;
            default:
                System.out.println("I don't know which one to order.");
                break;
        }
    }
}

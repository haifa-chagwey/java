package com.haifachagwey.inheritance;

public class Programmer extends Employee {

    private String[] programmingLanguages;

    public Programmer(String name, int age, String address, String experience) {
        // Calling the constructor of the parent class (Employee)
        super(name, age, address, experience);
    }

    public Programmer(String name, int age, String address, String experience, String[] programmingLanguages) {
        super(name, age, address, experience);
        this.programmingLanguages = programmingLanguages;
    }

    public String[] getProgrammingLanguages() {
        return programmingLanguages;
    }

    public void setProgrammingLanguages(String[] programmingLanguages) {
        this.programmingLanguages = programmingLanguages;
    }

    public void writeSomeCode() {
        // Calling sayHi function that is inherited from Employee class
        super.sayHi();
        System.out.println(this.name + " writing some code...");
    }

    @Override
    public void sayHi() {
        String str = "Hello, I am %s, I'm a programmer".formatted(this.name);
        System.out.println(str);
    };
}

package com.haifachagwey;

public class Person {

    private static int nbOfPersons;
    private static Person[] persons;
    private String firstName;
    private String lastName;
    private String email;

//    Static initialization block
    static {
//        We can only access static attributes and methods
        System.out.println("Start static initialization block");
        persons = new Person[10];
//        Business logic
        for (int i = 0; i < persons.length; i++) {
        }
        System.out.println("End static initialization block");
    }

//    Instance initialization block
    {
        System.out.println("Start instance initialization block");
        System.out.println("End instance initialization block");
    }

    public Person() {
        System.out.println("Invoking default constructor");
        nbOfPersons++;
    }

    public static int getNbOfPersons() {
        return nbOfPersons;
    }

    public static void setNbOfPersons(int nbOfPersons) {
        Person.nbOfPersons = nbOfPersons;
    }

    public static Person[] getPersons() {
        return persons;
    }

    public static void setPersons(Person[] persons) {
        Person.persons = persons;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}

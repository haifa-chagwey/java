package com.haifachagwey.abstraction;

import java.io.FileNotFoundException;

public class Main {
    public static void main(String[] args) throws FileNotFoundException {

        Animal dog = new Dog("Dog");
        Animal cat = new Cat("Cat");
        String path = "src/data.txt";
        new NumberExtractorReport().prepareAndSendReport(path);
        new EmailExtractorReport().prepareAndSendReport(path);
    }
}
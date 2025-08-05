package org.example;

public class HappyFortuneService implements FortuneService{

    @Override
    public String getFortune() {
        return "daily fortune!";
    }

}

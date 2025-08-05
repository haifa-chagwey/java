package com.haifachagwey.springcoredemo;


import org.springframework.stereotype.Component;

@Component
public class BaseballCoach implements Coach {

    public BaseballCoach() {
        System.out.println("Inside BaseballCoach constructor");
    }

    @Override
    public String getDailyWorkout() {
        return "Baseball coach daily workout";
    }
}

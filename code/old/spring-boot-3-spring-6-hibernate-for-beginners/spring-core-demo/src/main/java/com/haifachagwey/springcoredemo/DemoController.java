package com.haifachagwey.springcoredemo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DemoController {

    private Coach coach;

    @Autowired
    public DemoController(Coach coach) {
        System.out.println("Inside DemoController constructor");
        this.coach = coach;
    }

    @GetMapping("daily-workout")
    public String getDailyWorkout(){
        return coach.getDailyWorkout();
    }
}

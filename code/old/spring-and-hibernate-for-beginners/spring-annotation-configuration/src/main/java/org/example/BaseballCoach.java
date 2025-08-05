package org.example;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class BaseballCoach implements Coach{

    private FortuneService fortuneService;

    // Constructor injection
    // @Autowired annotation is not mandatory
    @Autowired
    public BaseballCoach(@Qualifier("happyFortuneService") FortuneService fortuneService) {
        this.fortuneService = fortuneService;
    }

    @Override
    public String getDailyWorkout() { return "Baseball coach daily workout"; }

    @Override
    public String getDailyFortune() {
        return "Baseball coach" +  fortuneService.getFortune();
    }
}

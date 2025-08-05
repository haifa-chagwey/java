package org.example;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class  CricketCoach implements Coach {

    private FortuneService fortuneService;

    //    Setter injection
    // @Autowired annotation is mandatory otherwise the field will be null
    @Autowired
    @Qualifier("happyFortuneService")
    public void setFortuneService(FortuneService fortuneService) {
        this.fortuneService = fortuneService;
    }
    //    Method injection
    //    @Autowired
    //    @Qualifier("happyFortuneService")
    //    public void doSomeCrazyStuff(FortuneService fortuneService) {
    //        this.fortuneService = fortuneService;
    //    }

    public FortuneService getFortuneService() {
        return fortuneService;
    }

    @Override
    public String getDailyWorkout() {
        return "Cricket coach daily workout";
    }

    @Override
    public String getDailyFortune() {
        return this.fortuneService.getFortune() + " " + "our cricket Coach";
    }
}

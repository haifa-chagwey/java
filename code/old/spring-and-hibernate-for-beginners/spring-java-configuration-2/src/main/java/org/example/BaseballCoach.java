package org.example;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;


@Component
public class BaseballCoach implements Coach{

    private FortuneService fortuneService;

    @Value("${foo.emailAddress}")
    private String emailAddress;

    @Value("${foo.team}")
    private String team;

    public BaseballCoach() {
    }

    //  Constructor injection
    @Autowired
    public BaseballCoach(FortuneService fortuneService) {
        this.fortuneService = fortuneService;
    }

    // Getters
    public FortuneService getFortuneService() {
        return fortuneService;
    }

    public String getTeam() {
        return team;
    }

    public String getEmailAddress() {
        return emailAddress;
    }

    // Setters

    @Autowired
    public void setFortuneService(FortuneService fortuneService) {
        this.fortuneService = fortuneService;
    }

    public void setEmailAddress(String emailAddress) {
        this.emailAddress = emailAddress;
    }

    public void setTeam(String team) {
        this.team = team;
    }

    @Override
    public String getDailyWorkout() {
        return "Baseball coach daily workout";
    }

    @Override
    public String getDailyFortune() {
        return "Baseball coach " + fortuneService.getFortune();
    }



}

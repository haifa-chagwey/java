package org.example;

import org.springframework.beans.factory.annotation.Value;

public class BaseballCoach implements Coach{

    private FortuneService fortuneService;

    @Value("${foo.emailAddress}")
    private String emailAddress;

    @Value("${foo.team}")
    private String team;

//  Constructor injection
    public BaseballCoach(FortuneService fortuneService) {
        this.fortuneService = fortuneService;
    }

    public FortuneService getFortuneService() {
        return fortuneService;
    }

    public String getTeam() {
        return team;
    }

    public String getEmailAddress() {
        return emailAddress;
    }

    @Override
    public String getDailyWorkout() {
        return "Baseball coach daily workout";
    }

    @Override
    public String getDailyFortune() {
        return "Baseball coach daily fortune";
    }
}

package org.example;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class TrackCoach implements Coach{

    //  Field injection

    @Autowired
    // @Autowired annotation is mandatory otherwise the field will be null
    @Qualifier("happyFortuneService")
    private FortuneService fortuneService;

    @Value("${foo.email}")
    private String email;

    @Value("${foo.team}")
    private String team;

    public String getEmail() { return this.email; }

    public String getTeam() {
        return this.team;
    }

    @Override
    public String getDailyWorkout() {
        return "Track Coach daily workout";
    }

    @Override
    public String getDailyFortune() {
        return "Track Coach" + " " + this.fortuneService.getFortune();
    }

}

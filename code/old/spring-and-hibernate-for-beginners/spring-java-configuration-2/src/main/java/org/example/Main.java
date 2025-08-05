package org.example;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {
    public static void main(String[] args) {

        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(SportConfig.class);

//        Constructor injection
//        HappyFortuneService happyFortuneService = new HappyFortuneService();
//        BaseballCoach baseballCoach = new BaseballCoach(happyFortuneService);

//        Setter Injection
//        BaseballCoach baseballCoach = new BaseballCoach();
//        HappyFortuneService happyFortuneService = new HappyFortuneService();
//        baseballCoach.setFortuneService(happyFortuneService);

        BaseballCoach baseballCoach = context.getBean("baseballCoach", BaseballCoach.class);

        System.out.println(baseballCoach.getDailyWorkout());
        System.out.println(baseballCoach.getDailyFortune());
        System.out.println(baseballCoach.getEmailAddress());
        System.out.println(baseballCoach.getTeam());

        System.out.println(baseballCoach.getFortuneService().getFortune());

        context.close();
    }
}
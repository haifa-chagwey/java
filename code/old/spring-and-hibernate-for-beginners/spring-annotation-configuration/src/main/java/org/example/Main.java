package org.example;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {
    public static void main(String[] args) {
        ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("applicationContext.xml");
//        Coach theCoach = context.getBean("tennisCoach", Coach.class);
//        Coach theCoach = context.getBean("baseballCoach", Coach.class);
//        Coach theCoach = context.getBean("cricketCoach", Coach.class);
        TrackCoach theCoach = context.getBean("trackCoach", TrackCoach.class);
        System.out.println(theCoach.getDailyWorkout());
        System.out.println(theCoach.getDailyFortune());
        System.out.println(theCoach.getEmail());
        System.out.println(theCoach.getTeam());
        context.close();
    }
}
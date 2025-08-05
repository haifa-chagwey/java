package org.example;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class MySpringApp {

	public static void main(String[] args) {

		// load the spring configuration file
		ClassPathXmlApplicationContext context = 
				new ClassPathXmlApplicationContext("applicationContext.xml");

		// retrieve beans from spring container
		System.out.println("***** Baseball Coach *****");

//		Coach theCoach = context.getBean("myBaseballCoach", BaseballCoach.class);
//		System.out.println(theCoach.getDailyWorkout());
//		System.out.println(theCoach.getDailyFortune());

		System.out.println("***** Cricket Coach *****");

		CricketCoach myCoach = context.getBean("myCricketCoach", CricketCoach.class);
		System.out.println(myCoach.getDailyWorkout());
		System.out.println(myCoach.getDailyFortune());
		System.out.println(myCoach.getEmailAddress());
		System.out.println(myCoach.getTeam());

		// close the context
		context.close();
	}

}








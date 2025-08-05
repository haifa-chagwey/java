package org.example;

public class BaseballCoach implements Coach {

	private FortuneService fortuneService;
	private TestClass testClass;

	//	Constructor injection
	//	Injecting an interface

	public BaseballCoach(FortuneService fortuneService, TestClass testClass) {
		this.fortuneService = fortuneService;
	}

	@Override
	public String getDailyWorkout() {
		return "Baseball coach daily workout!";
	}

	@Override
	public String getDailyFortune() {
		return "Baseball coach " + fortuneService.getFortune();
	}
}









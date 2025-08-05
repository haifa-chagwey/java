package org.example;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;

// Class-level annotation indicating that an object is a source of bean definitions
@Configuration
@PropertySource("classpath:sport.properties")
public class SportConfig {

    @Bean
    public FortuneService happyFortuneService() {
        return new HappyFortuneService();
    }

    @Bean
//  the method name defines the bean id
    public BaseballCoach baseballCoach() {
        return new BaseballCoach(happyFortuneService());
    }
}

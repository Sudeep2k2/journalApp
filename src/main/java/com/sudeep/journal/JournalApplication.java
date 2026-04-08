package com.sudeep.journal;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.core.env.ConfigurableEnvironment;
import org.springframework.data.mongodb.MongoDatabaseFactory;
import org.springframework.data.mongodb.MongoTransactionManager;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.annotation.EnableTransactionManagement;

@SpringBootApplication
@EnableTransactionManagement
public class JournalApplication {

	public static void main(String[] args) {
		SpringApplication.run(JournalApplication.class, args);
//      Used to print the current active profile in the terminal itself
//		ConfigurableApplicationContext context = SpringApplication.run(JournalApplication.class, args);      => Here, we create a context variable
//		ConfigurableEnvironment environment = context.getEnvironment();       => Then, we use the method getEnvironment() over the created context variable
//		String activeProfile = environment.getActiveProfiles()[0];           => Later, we use getActiveProfiles() method inorder to get the Active Profiles that we have currently. Since it is an array, we want only the first position which has the Profile name, so we do [0] and store it in activeProfile. It is an array because when we set the active profile using "spring.active.profile: dev", this accepts multiple profiles and we can pass multiple profiles as comma separated values. This is useful when we have 2 different configurations in different configuration files. Like configuration about context-path in one config file (Ex : dev) and configuration about ports in another one (Ex : prod). Then, in application.properties or application.yml, we should write spring.active.profile: dev, prod. Now both will be considered
//		System.out.println(activeProfile);      => We print the active profile
	}

	@Bean
	public PlatformTransactionManager falana(MongoDatabaseFactory dbFactory) {
		return new MongoTransactionManager(dbFactory);
	}

}

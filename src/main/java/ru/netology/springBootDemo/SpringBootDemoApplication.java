package ru.netology.springBootDemo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class SpringBootDemoApplication {

	public static void main(String[] args) {


		ApplicationContext context = SpringApplication.run(SpringBootDemoApplication.class, args);
		SystemProfile profile = context.getBean(SystemProfile.class);
		System.out.println(profile.getProfile());
	}

}

package com.pbs.helper;

import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Component
@Order(1)
public class PreRunner implements CommandLineRunner {

	@Override
	public void run(String... args) throws Exception {
		System.out.println("I am at pre runner stage");
		
		afterBootLogic();
	}
	private void afterBootLogic() {
		System.out.println("Application has been booted, To execute any logic ONE TIME after the Spring Boot application "
				+ "has fully started.");
	}

}

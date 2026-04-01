package com.pbs.helper;

import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Order(5)
@Component
public class PostRunner implements CommandLineRunner {

	@Override
	public void run(String... args) throws Exception {
		
		System.out.println("===================================================================================");
		
		System.out.println("Application beans has been printed.");

		System.out.println("this is the last runner in the sequence, then all thread will be free & no runner will run in the "
				+ "background & application ready to accept requests from external apps.");
	}

}

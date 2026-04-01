package com.pbs;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Application {

    public static void main(String[] args) {
    	System.out.println("start main program..");
        
    	SpringApplication.run(Application.class, args);
    	
    	//System.exit(0);
    }
}

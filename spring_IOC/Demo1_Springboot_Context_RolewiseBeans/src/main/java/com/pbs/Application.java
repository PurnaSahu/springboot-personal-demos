package com.pbs;

import java.util.Arrays;

import org.springframework.beans.factory.config.BeanDefinition;
import org.springframework.beans.factory.config.ConfigurableListableBeanFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class Application {

    public static void main(String[] args) {
    	/*
    	 * We have created multiple CommandLineRunner. after application booting finish, it will start running all the Components 
    	 * automatically at a time, hence we have defined the Order of execution as well.
    	 */
    	SpringApplication.run(Application.class, args);
    	System.exit(0);
    }
}

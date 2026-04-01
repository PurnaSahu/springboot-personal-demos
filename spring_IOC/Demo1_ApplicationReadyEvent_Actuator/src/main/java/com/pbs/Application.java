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
    	 * We are going to use EventListener and Actuator to print Beans, 
    	 * 2 different ways of doing the same thing.
    	 */
    	SpringApplication.run(Application.class, args);
    	//System.exit(0);
    }
}

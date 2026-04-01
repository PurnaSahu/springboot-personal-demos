package com.pbs.helper;

import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.ApplicationContext;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
public class BeanPrinterEvent {
	
	/*
	 * Based on what & How we want to print Bean details, we have to define ApplicationContext or
	 * ConfigurableApplicationContext, here, i'm going to define simple Bean Details, for that going to use
	 * ApplicationContext.
	 * 
	 * 6. Here, we are going to print the Bean details, after the ApplicationContext is ready.
	 * 
	 * Here, we have done constructor based Bean injection, the recommended approach
	 */
	private final ApplicationContext context;
	
	public BeanPrinterEvent(ApplicationContext context) {
		this.context=context;
	}
	
	@EventListener(ApplicationReadyEvent.class)
	public void printBeans() {
		String[] beans = context.getBeanDefinitionNames();
		
		for(String bean : beans) {
			System.out.println(bean);
		}
	}
}

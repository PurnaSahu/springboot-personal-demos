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
    	System.out.println("start main program..");
        
    	/*
    	 * 1. Simple way of printing Beans using ApplicationContext
    	 * all types of Beans will get printed
    	 * ✔ All Spring beans
    	 * ✔ Auto-config beans
    	 * ✔ Your custom beans
    	 */
    	/*
    	System.out.println("1. ==========================================================================\n");
    	ApplicationContext ctx = SpringApplication.run(Application.class, args);
    	String[] beans = ctx.getBeanDefinitionNames();
    	Arrays.sort(beans);
    	
    	for(String bean : beans) {
    		System.out.println(bean);
    	}
    	*/
    	/*
    	 * 2. With Bean Type & Scope (More Detailed), for this we need ConfigurableApplicationContext
    	 */
    	/*
    	System.out.println("2. ==========================================================================\n");
    	ConfigurableApplicationContext ctx = SpringApplication.run(Application.class, args);
    	ConfigurableListableBeanFactory factory = ctx.getBeanFactory();
    	
    	String[] beans = factory.getBeanDefinitionNames();
    	for(String beanName : beans) {
    		BeanDefinition bd = factory.getBeanDefinition(beanName);
    		
    		System.out.println(
    		        beanName + " | scope=" + bd.getScope() + " | lazy=" + bd.isLazyInit()
    		    );
    	}
    	*/
    	
    	/*
    	 * 3. Print Bean Name + Class Name (Very Useful) -> will use ApplicationContext
    	 */
    	
    	System.out.println("3. ==========================================================================\n");
    	ApplicationContext ctx = SpringApplication.run(Application.class, args);
    	String[] beans = ctx.getBeanDefinitionNames();
    	for(String beanName : beans) {
    		Object bean = ctx.getBean(beanName);
    		System.out.println(beanName + " --> " + bean.getClass().getName());
    	}
    	
    	
    	System.exit(0);
    }
}

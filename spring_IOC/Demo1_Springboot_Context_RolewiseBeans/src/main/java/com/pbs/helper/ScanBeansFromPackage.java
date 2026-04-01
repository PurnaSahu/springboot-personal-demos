package com.pbs.helper;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.config.BeanDefinition;
import org.springframework.beans.factory.config.ConfigurableListableBeanFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.Profile;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Order(3)
@Component
@Profile("test")
public class ScanBeansFromPackage implements CommandLineRunner {

	String basePackage = "com.pbs";
	
	/* 
		We are printing the Beans in another class at runtime(for this we take help of CommandLiner), 
		not in the main class, hence we have to inject the Container here.
	*/
	/*
	 * 5. Print Beans of a Specific Package only. 
	 */
	@Autowired
	ConfigurableApplicationContext ctx;
	
	/*
	 * Misses beans created via @Bean
	 * Proxies may hide real class
	 * 
	 * Hence its better to fetch Beans with role specific.
	 */
	@Override
	public void run(String... args) throws Exception {
		String[] beanNames = ctx.getBeanDefinitionNames();
		System.out.println("==========================================================================================");
		System.out.println("we are in another runner, where we will print package specific Bean details only");
		
		for(String bean : beanNames) {
			ConfigurableListableBeanFactory beanFactory = ctx.getBeanFactory();
			BeanDefinition def = beanFactory.getBeanDefinition(bean);
			
			String className = def.getBeanClassName();
			
			/*
			 * Link a bean to its auto-config class, Spring stores source metadata in BeanDefinition.
			 */
			Object source= def.getSource();
			
			//String className = context.getBeanFactory().getBeanDefinition(name).getBeanClassName();
			
			if ((className != null && className.startsWith(basePackage)) && source != null) {
		        System.out.println(bean + " -> " + className +" -> "+source);
		    }
			
			
		}
	}

}

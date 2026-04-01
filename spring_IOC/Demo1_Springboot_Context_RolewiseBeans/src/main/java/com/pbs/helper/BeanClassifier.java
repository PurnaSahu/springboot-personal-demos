package com.pbs.helper;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.config.BeanDefinition;
import org.springframework.beans.factory.config.ConfigurableListableBeanFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.Profile;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
/*
 * Marked it as Component, so Spring will create a Bean for this class at run time & manage it.
 */
/*
 * 4. Role wise Bean definition printed
 */
@Order(2)
@Component
@Profile("dev")
public class BeanClassifier implements CommandLineRunner{

	@Autowired
	private ConfigurableApplicationContext ctx;
	
	@Override
	public void run(String... args) throws Exception {
		// 1. we need the ConfigurableApplicationContext only & from there to fetch BeanFactory
		ConfigurableListableBeanFactory beanFactory = ctx.getBeanFactory();
		
		/*
		 * APPLICATION BEANS (User-defined)
			Created by you using:
				@Component
				@Service
				@Repository
				@Controller
				@Bean
		 */
		System.out.println("\n===== APPLICATION (USER) BEANS =====");
		printByRole(beanFactory, BeanDefinition.ROLE_APPLICATION);
		
		/*
		 * SUPPORT BEANS (Auto-configuration helpers)
			Created by Spring Boot to support my app
				Auto-configured DataSource helpers
				Web MVC config adapters
				Jackson converters
		These are not core framework beans, but not written by me
		 */
		System.out.println("\n===== SUPPORT (AUTO-CONFIG) BEANS =====");
        printByRole(beanFactory, BeanDefinition.ROLE_SUPPORT);

        /*
         * INFRASTRUCTURE BEANS (Spring internal)
			Pure Spring framework internals:
				internalAutowiredAnnotationProcessor
				transactionAdvisor
				AOP proxies
				Lifecycle processors
         */
        System.out.println("\n===== INFRASTRUCTURE (SPRING INTERNAL) BEANS =====");
        printByRole(beanFactory, BeanDefinition.ROLE_INFRASTRUCTURE);
	}
	
	/*
	 * We don't need Runner only to do this, we can try alternate way as well as below;
	 * 
	 * @EventListener(ApplicationReadyEvent.class)
		public void printBeans() { }
	 */
	private void printByRole(ConfigurableListableBeanFactory factory, int role) {
		String[] beanNames = factory.getBeanDefinitionNames();
		for(String beanName : beanNames) {
			BeanDefinition bd = factory.getBeanDefinition(beanName);
			if(bd.getRole()==role) {
				System.out.println(beanName+"--->"+bd.getBeanClassName());
			}
		}
	}

}

package com.pbs.configuration;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import com.pbs.interceptor.MyInterceptor;

@Configuration
public class MyConfig implements WebMvcConfigurer{

	@Override
	public void addInterceptors(InterceptorRegistry registry) {
		
		//register the Interceptor -> so, any request reaches DS, it will c automatically for this Interceptor.
		registry.addInterceptor(new MyInterceptor())
				.addPathPatterns("/emp/controller/**")
				.excludePathPatterns("/api/auth");
	}
}

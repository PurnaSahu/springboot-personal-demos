package com.pbs.interceptor;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;

/*
 * Right now, i'm not making it as Bean/Component, hence its not available internally inside 
 * ApplicationContext. We have to manually create Object of this Interceptor to inject/register it.
 */
public class MyInterceptor implements HandlerInterceptor{

	@Override
	public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler)
			throws Exception {
		//modify the incomming request, before it reaches to controller layer
		System.out.println("inside prehandler, Path info is: "+request.getPathInfo()
		+" URI is: "+request.getRequestURL());
		return true;
	}

	@Override
	public void postHandle(HttpServletRequest request, HttpServletResponse response, Object handler,
			ModelAndView modelAndView) throws Exception {
		//modify the response generated from Controller layer, before it reaches to Client.
		System.out.println("fetching info from response: "+response.getContentType());
	}

	@Override
	public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex)
			throws Exception {
		//clean up operation
		System.out.println("after all operation done, it will execute like finally block");
	}
	
}

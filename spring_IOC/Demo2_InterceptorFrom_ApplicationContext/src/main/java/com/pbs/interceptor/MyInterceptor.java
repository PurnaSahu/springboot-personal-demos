package com.pbs.interceptor;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;

import com.pbs.dao.EmployeeDAO;

/*
 * Now i'm making it as Bean/Component, hence its available inside 
 * ApplicationContext. We can now access Beans of applications from ApplicationContext, inside my Interceptor & do certain 
 * operation before it reach to Controller.
 */
@Component
public class MyInterceptor implements HandlerInterceptor{

	@Autowired
	private EmployeeDAO dao;
	
	@Override
	public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler)
			throws Exception {
		//modify the incomming request, before it reaches to controller layer
		System.out.println("inside prehandler, Path info is: "+request.getPathInfo()
		+" URI is: "+request.getRequestURL());
		
		/*
		 * Now i can access all beans from ApplicationContext & use them as per requirement before it reaches to Controller layer.
		 * i want to hit to DB & do some operation(like show DBs, data inside DB) before i hit controller layer or want to 
		 * perform caching before i hit few handler methods written in certain controllers.
		 * 
		 * Note: no matter, what & how many the client hitting any handler method path but if we have allowed that path then for all
		 * handler methods inside that path this Interceptor will run every time.
		 */
		System.out.println(dao.mapOfEmloyees.values());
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

package com.pbs.dao;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Repository;

import com.pbs.bussiness.bean.DbWriteEvent;
import com.pbs.bussiness.bean.Employee;
import com.pbs.bussiness.bean.UserRegisteredEvent;
/*
 * 2. This is the place where that event will occur & when it will occur we will inform Spring & pass 
 * the event details.
 */
@Repository
public class EmployeeDAO {

	public static Map<Integer, Employee> mapOfEmloyees = new LinkedHashMap<Integer, Employee>();
	static int count = 10004;
	static {
		mapOfEmloyees.put(10001, new Employee("Jack", 10001, 12345.6, 1001));
		mapOfEmloyees.put(10002, new Employee("Justin", 10002, 12355.6, 1002));
		mapOfEmloyees.put(10003, new Employee("Eric", 10003, 12445.6, 1003));
	}

	@Autowired
	private ApplicationEventPublisher pub;
	
	public Collection<Employee> getAllEmployee() {
		return mapOfEmloyees.values();
	}

	public Employee getEmployeeDetailsById(int id) {
		return mapOfEmloyees.get(id);
	}

	public Integer addEmployee(Employee employee) {
		count++;
		employee.setEmployeeId(count);
		mapOfEmloyees.put(count, employee);
		
		//event occured
		pub.publishEvent(new DbWriteEvent("INSERT", "Employee", employee));
		
		//another event, when user created 1st time
		pub.publishEvent(new UserRegisteredEvent("abc@gmail.com", "abc"));
		
		return count;
	}

	public Employee updateEmployee(Employee employee) {
		mapOfEmloyees.put(employee.getEmployeeId(), employee);
		
		//event occured
		pub.publishEvent(new DbWriteEvent("UPDATE", "Employee", employee));
		
		return employee;
	}

	public Employee removeEmployee(int id) {
		Employee emp = mapOfEmloyees.remove(id);
		
		//event occured, write operation done with DB
		pub.publishEvent(new DbWriteEvent("DELETE", "Employee", emp));
		
		return emp;
	}

}

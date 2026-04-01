package com.pbs.bussiness.bean;
/*
 * Created a DTO to Define an event representing DB modification.
 * 1. This is the 1st step, bcoz it holds the event.
 */
public class DbWriteEvent {

	private String operation;
	private String entityName;
	private Employee emp;
	public String getOperation() {
		return operation;
	}
	
	public String getEntityName() {
		return entityName;
	}
	
	public Employee getEmp() {
		return emp;
	}

	public DbWriteEvent(String operation, String entityName, Employee emp) {
		super();
		this.operation = operation;
		this.entityName = entityName;
		this.emp = emp;
	}
	
}

package com.pbs.helper;

import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

import com.pbs.bussiness.bean.DbWriteEvent;


/*
 * Creating an Event Listener.
 * 
 * This method runs whenever the event occurs. whenever in DB we perform any Write operation 
 * (DELETE/MODIFY/CREATE/UPDATE), those events will be immediately listened by this method & here we will 
 * write the logic to do post-event.
 * 
 * 3. Once the event will occur then what to do, thos logic will be written here & spring will 
 *    internally takes care of it to run dynamically.
 */

@Component
public class DbWriteListener {
	
	/*
	 * we must need to pass the event as parameter, either via Annotation or via method.
	 */
	@EventListener
	public void postDbWriteEvent(DbWriteEvent event){
		
		System.out.println("The Operation on DB performed is: "+event.getOperation()+
				"The Entity on which it's done is: "+event.getEntityName()+
				"The opertaion that happened on DB is:"+event.getEmp());
	}
}

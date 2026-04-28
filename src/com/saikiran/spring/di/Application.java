package com.saikiran.spring.di;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Application {
	public static void main(String args[])
	{
		ApplicationContext container = new AnnotationConfigApplicationContext(ApplicationConfiguration.class);
		
		Student std = (Student) container.getBean("student");
		
		Address a=std.address;
	
		System.out.println(a);
		
		System.out.println(a.getPincode());
		System.out.println(a.getVname());
		
		
        
	    
	}
	
}

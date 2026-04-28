package com.saikiran.spring.di;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Student {
	
	private String name;
	private int id;
	
	@Autowired
//	public Address addressOne; 

	public Address  address;    
	
	public Student()
	{
		System.out.println("Student object is created");
	}
	
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public Address getStdaddress() {
		return address;
	}
	
	
	

}

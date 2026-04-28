package com.saikiran.spring.di;
import org.springframework.stereotype.Component;

@Component
public class Address 
{
	
	private int pincode;
	private String vname;
	
   public Address()
   {
	   System.out.println("address Object is created");
   }
	
	public int getPincode() {
		return pincode;
	}
	public void setPincode(int pincode) {
		this.pincode = pincode;
	}
	public String getVname() {
		return vname;
	}
	public void setVname(String vname) {
		this.vname = vname;
	}
	

}

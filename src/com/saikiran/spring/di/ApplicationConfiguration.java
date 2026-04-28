package com.saikiran.spring.di;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@ComponentScan("com.*")
@Configuration
public class ApplicationConfiguration {
	
	@Bean()
	public Address addressOne()
	{
		Address bean=new Address();
		bean.setPincode(521329);
		bean.setVname("vaivaka");
		
		return bean;
	}

}

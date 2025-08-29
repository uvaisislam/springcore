package com.spring.springcore.javaconfig;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class JavaConfig {
	
	@Bean
	public Student getStudent() {
		return new Student(1234, getAddress());
	}
	
	@Bean 
	public Address getAddress() {
		return new Address();
	}

}

package com.spring.springcore.autowire;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Test {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ApplicationContext context = new ClassPathXmlApplicationContext("com/spring/springcore/autowire/autoconfig.xml");
		Employee employee = context.getBean("employee3", Employee.class);
		System.out.println(employee);

	}

}

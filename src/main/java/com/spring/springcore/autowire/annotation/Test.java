package com.spring.springcore.autowire.annotation;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Test {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ApplicationContext context = new ClassPathXmlApplicationContext("com/spring/springcore/autowire/annotation/autoconfig.xml");
		Employee employee = context.getBean("employee", Employee.class);
		System.out.println(employee);

	}

}

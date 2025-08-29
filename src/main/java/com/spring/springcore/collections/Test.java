package com.spring.springcore.collections;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Test {
	
	public static void main(String[] args) {
		ApplicationContext context = new ClassPathXmlApplicationContext("com/spring/springcore/collections/collectionsconfig.xml");
		Employee emp1 = (Employee) context.getBean("employee1");
		System.out.println(emp1);
	}

}

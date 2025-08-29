package com.spring.springcore.lifecycle;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.AbstractApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Test {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		AbstractApplicationContext context = new ClassPathXmlApplicationContext("com/spring/springcore/lifecycle/config.xml");
		
		//registering shutdownHook to call destroy method
		context.registerShutdownHook();
		Car car = (Car) context.getBean("car");
		System.out.println(car);
		
		Bike bike = (Bike) context.getBean("bike");
		System.out.println(bike);
		
		Book book = (Book) context.getBean("book");
		System.out.println(book);

	}

}

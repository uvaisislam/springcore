package com.spring.springcore.reference;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Test {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ApplicationContext context = new ClassPathXmlApplicationContext("com/spring/springcore/reference/referenceconfig.xml");
		A a = (A) context.getBean("refA");
		System.out.println(a);
		System.out.println(a.getOb().getY());
		
		A a1 = (A) context.getBean("refA1");
		System.out.println(a1);
		
		A a2 = (A) context.getBean("refA2");
		System.out.println(a2);

	}

}

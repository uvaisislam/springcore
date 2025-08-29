package com.spring.springcore.constructorinjection;

public class Person {

	private String name;
	private int personId;
	private Certificate cert;

	public Person(String name, int personId, Certificate cert) {
		super();
		this.name = name;
		this.personId = personId;
		this.cert = cert;
	}

	@Override
	public String toString() {
		return "Person [name=" + name + ", personId=" + personId + ", cert=" + cert + "]";
	}

	public Person(String name, int personId) {
		super();
		this.name = name;
		this.personId = personId;
	}

}

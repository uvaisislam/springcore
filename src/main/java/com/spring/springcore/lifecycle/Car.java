package com.spring.springcore.lifecycle;

public class Car {
	private double price;

	@Override
	public String toString() {
		return "Car [price=" + price + "]";
	}

	public Car(double price) {
		super();
		this.price = price;
		System.out.println("inside contructor");
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
		System.out.println("inside setPrice()");
	}
	
	public void init() {
		System.out.println("inside init");
	}
	
	public void destroy() {
		System.out.println("inside destroy");
	}

	public Car() {
		super();
		// TODO Auto-generated constructor stub
	}

}

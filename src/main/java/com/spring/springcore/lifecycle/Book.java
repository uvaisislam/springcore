package com.spring.springcore.lifecycle;

import javax.annotation.PostConstruct;
import javax.annotation.PreDestroy;

public class Book {
	
	private String bookName;

	@Override
	public String toString() {
		return "Book [bookName=" + bookName + "]";
	}

	public Book() {
		super();
		// TODO Auto-generated constructor stub
	}

	public String getBookName() {
		return bookName;
	}

	public void setBookName(String bookName) {
		this.bookName = bookName;
	}
	
	@PostConstruct
	public void start() {
		System.out.println("Book : start method");
	}
	
	@PreDestroy
	public void end() {
		System.out.println("Book : end method");
	}

}

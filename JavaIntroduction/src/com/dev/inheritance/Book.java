package com.dev.inheritance;

public class Book {
	private String title,author,isbn;
	public Book(String title, String author, String isbn) {
		super();
		this.title = title;
		this.author = author;
		this.isbn = isbn;
	}
	public void displayInfo()
	{
		System.out.println("book details are:"+title+" "+author+" "+isbn);
	}
}

package com.dev.inheritance;

public class PrintedBook extends Book {
	private String shelfLoc;
	public PrintedBook(String title, String author, String isbn,String shelfLoc) {
		super(title, author, isbn);
		this.shelfLoc=shelfLoc;
		// TODO Auto-generated constructor stub
	}
	public void borrow() {
		System.out.println("borrowed");
	}

}

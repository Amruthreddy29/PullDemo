package com.dev.inheritance;

public class EBook extends Book{
	private double fileSize;
	public EBook(String title, String author, String isbn,double fileSize) {
		super(title, author, isbn);
		this.fileSize=fileSize;
		// TODO Auto-generated constructor stub
	}
	public void download() {
		System.out.println(" is being downloaded of size "+fileSize);
	}

}

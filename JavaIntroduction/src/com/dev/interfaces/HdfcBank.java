package com.dev.interfaces;

public class HdfcBank implements Bank{
	public void credit() {
		System.out.println("HDFC credit method");
	}
	public void debit() {
		System.out.println("HDFC debit method");
	}
	public void calcInterest() {
		System.out.println("HDFC calc interest-2%");
	}

}

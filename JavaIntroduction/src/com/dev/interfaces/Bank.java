package com.dev.interfaces;

public interface Bank {
	public void credit();
	public void debit();
	public void calcInterest();
	int minBalance=100;
	public static void staticMethod() {
		System.out.println("statci method in bank");
	}
//	public void defaultMethod() {
//		
//	}

}

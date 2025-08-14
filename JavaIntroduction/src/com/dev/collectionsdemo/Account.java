package com.dev.collectionsdemo;

public class Account {
	private long accno;
	private double balance;
	public Account(int accno, double balance) {
//		super();
		this.accno = accno;
		this.balance = balance;
	}
	public long getAccno() {
		return accno;
	}
	public void setAccno(long accno) {
		this.accno = accno;
	}
	public double getBalance() {
		return balance;
	}
	public void setBalance(double balance) {
		this.balance = balance;
	}
	
}

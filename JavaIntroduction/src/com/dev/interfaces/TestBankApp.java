package com.dev.interfaces;

public class TestBankApp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Bank hdfc1=new HdfcBank();
		hdfc1.credit();
		hdfc1.calcInterest();
		hdfc1.debit();

	}

}

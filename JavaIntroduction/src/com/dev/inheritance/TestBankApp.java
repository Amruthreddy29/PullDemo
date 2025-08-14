package com.dev.inheritance;

public class TestBankApp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		SavingsAccount sa=new SavingsAccount("SBI1001",1000.0,5.0);
		sa.deposit(500);
		System.out.println("Before:"+sa.getBalance());
		sa.addInterest();
		System.out.println("After adding interest:"+sa.getBalance());
		sa.withDraw(375);
		System.out.println("After Withdraw:"+sa.getBalance());
	}

}

package com.dev.polymorphism;

public class BankScenario {
	private int accno;
	private String holdername;
	private double depositamt;
	public BankScenario() {
		this.accno=1234;
	}
	public BankScenario(String name) {
		this();
		this.holdername=name;
	}
	public BankScenario(String name,double depositamt) {
		this(name);
		this.depositamt=depositamt;
	}
	public void viewBankDetails()
	{
		System.out.println(accno+":"+holdername+":"+depositamt);
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		BankScenario acc1=new BankScenario();
		acc1.viewBankDetails();
		BankScenario acc2=new BankScenario("Smith");
		acc2.viewBankDetails();
		BankScenario acc3=new BankScenario("James",1000000);
		acc3.viewBankDetails();
	
	}

}

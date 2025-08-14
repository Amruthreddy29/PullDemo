package com.dev.onlineshoppingsys;

public class Customer {
	String name;
	String address;
	public void login()
	{
		System.out.println("Logged in");
	}
	public void logout()
	{
		System.out.println("Logged out");
	}
	public void selectProduct(String Product)
	{
		System.out.println("selected"+Product);

	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Customer cust=new Customer();
		cust.login();
		cust.logout();
		cust.selectProduct("bag");
	}

}

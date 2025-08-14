package com.dev.collectionsdemo;
import java.util.*;
import java.util.Map.Entry;
public class BankHashMap {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		HashMap<Customer,Account> cusAccDetails=new HashMap<>();
		cusAccDetails.put(new Customer(111,"Smith"),new Account(123456,800000.00));
		cusAccDetails.put(new Customer(112,"Smithy"),new Account(1234567,800000.00));
		cusAccDetails.put(new Customer(113,"Smitha"),new Account(12345678,800000.00));
		
		//to display custname from customerclass and acc balance from account class
		Set<Entry<Customer,Account>> custDetails=cusAccDetails.entrySet();
		
		for(Entry<Customer,Account> item:custDetails) {
			Customer c=item.getKey();
			Account a=item.getValue();
			System.out.println(c.getName()+" "+a.getBalance());		
		}
		}

}

package com.dev.interfaces;

public class Bike extends Vehicle implements Insurable{
	public void insure() {
		System.out.println("bike insure");
	}
}

package com.dev.interfaces;

public class Car extends Vehicle implements Insurable{
	public void insure() {
		System.out.println("car insure");
	}
}
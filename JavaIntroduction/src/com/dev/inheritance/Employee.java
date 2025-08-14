package com.dev.inheritance;

public class Employee {
	private String name;
	private double salary;
	public Employee(String name, double salary) {
		//super();
		this.name = name;
		this.salary=salary;
	}

	public void calculateBonus() {
		double bonus=getSalary()*0.05;
		setSalary(getSalary() + bonus);
	}

	public double getSalary() {
		return salary;
	}

	public void setSalary(double salary) {
		this.salary = salary;
	}
}

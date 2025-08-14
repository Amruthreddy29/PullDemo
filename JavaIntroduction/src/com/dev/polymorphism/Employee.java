package com.dev.polymorphism;

public class Employee {
	private int empId;
	private String empName;
	private int age;
	private final String companyName="Deloitte";
	private double salary;
	private String designation;
	public Employee()
	{
		this.empId=111;
	}
	public Employee(String empName)
	{
		this();
		this.empName=empName;
	}
	public Employee(int age,double salary,String designation)
	{
		this("Amruth");
		this.age=age;
		this.salary=salary;
		this.designation=designation;
	}
	public boolean equals(Object obj) {
		if(this==obj)
			return true;
		else if(obj==null)
			return false;
		else if(getCalass)
		}
}

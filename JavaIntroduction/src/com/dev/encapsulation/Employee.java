package com.dev.encapsulation;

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
	public void setAge(int age)
	{
		if(age>=20 && age<=60) {
			this.age=age;
		}else {
			System.out.println("Incorrect age::");
		}
	}
	public double getBonus()
	{
		double sal=this.salary;
		if(sal<=500000) {
		return sal+sal*0.02;
		}else if(sal>500000 && sal<=800000) {
			return sal+sal*0.05;
		}else {
			return sal+sal*0.06;
		}
	}
	public void viewDetails()
	{
		System.out.println(empId+" "+empName+" "+age+" "+salary+" "+companyName+" "+getBonus()+" "+designation);
	}
	
}

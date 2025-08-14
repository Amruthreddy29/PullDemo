package com.dev.inheritance;

public class Manager extends Employee{
	public Manager(String name, double salary,int teamSize) {
		super(name, salary);
		this.teamSize=teamSize;
		// TODO Auto-generated constructor stub
	}
	private int teamSize;
	public void calculateBonus() {
		//System.out.println(super.getSalary());
		double bonus=getSalary()*0.08;
		setSalary(getSalary()+bonus);
	}
}

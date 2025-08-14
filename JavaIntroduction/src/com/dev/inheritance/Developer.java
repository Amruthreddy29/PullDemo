package com.dev.inheritance;

public class Developer extends Employee{
	private String progLanguauge;
	public Developer(String name, double salary,String progLanguauge) {
		super(name, salary);
		this.progLanguauge=progLanguauge;
		// TODO Auto-generated constructor stub
	}
	public void calculateBonus() {
		setSalary(super.getSalary());
		double bonus=getSalary()*0.06;
		setSalary(getSalary()+bonus);
	}

}

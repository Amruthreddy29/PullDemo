package com.dev.inheritance;

public class TestEmployeeApp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Manager m1=new Manager("James",800000,12);
		//System.out.println(m1.getSalary());
		m1.calculateBonus();
		System.out.println(m1.getSalary());
//		Developer d1=new Developer("Stancy",900000,"JAVA");
//		System.out.println(d1.getSalary());
//		d1.calculateBonus();
//		System.out.println(d1.getSalary());

	}

}

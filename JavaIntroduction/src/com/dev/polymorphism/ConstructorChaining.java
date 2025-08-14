package com.dev.polymorphism;

public class ConstructorChaining {
	private int rno;
	private String sname;
	private int age;
	private String majorsub;
	public ConstructorChaining() {
		this.rno=123;
		
	}
	public ConstructorChaining(String name) {
			this();
			this.sname=name;
	}
	public ConstructorChaining(String name,int age) {
		this(name);
		this.age=age;
	}
	public ConstructorChaining(String name,int age,String sub) {
		this(name,age);
		this.majorsub=sub;
	}
	
	public void viewStudentDetails()
	{
		System.out.println(rno+" "+sname+" "+age+" "+majorsub);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ConstructorChaining stu1=new ConstructorChaining();
		stu1.viewStudentDetails();
		ConstructorChaining stu2=new ConstructorChaining("James");
		stu2.viewStudentDetails();
		ConstructorChaining stu3=new ConstructorChaining("Smith",30);
		stu3.viewStudentDetails();
		ConstructorChaining stu4=new ConstructorChaining("Stancy",25,"IT");
		stu4.viewStudentDetails();

	}

}

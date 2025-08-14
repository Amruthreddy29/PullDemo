package com.dev.polymorphism;

public class ThisKeyword {
	private int val1;
	private int val2;
//	void display()
//	{
//		System.out.println("welcome to java");
//	}
//	void invoke() {
//		this.display();
//	}
//	
//	static void method1()
//	{
//		System.out.println("i am static");
//	}
	public ThisKeyword(int v1 ){
		this.val1=v1;
		System.out.println("1 arg constructor");
	}
	public ThisKeyword(int v1,int v2){
		this(v1);
		this.val2=v2;
		System.out.println("2 args cons");
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ThisKeyword tk=new ThisKeyword(12,22);


	}

}

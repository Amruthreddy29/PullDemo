package com.dev.polymorphism;

public class StaticMethodOverloading {

	public static int add(int a,int b)
	{
		return a+b;
	}
	public static double add (double a,double b)
	{
		return a+b;
	}
	public static String add(int a,String b)
	{
		return a+b;
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		StaticMethodOverloading smo=new StaticMethodOverloading();
		System.out.println(smo.add(15,20));
		System.out.println(smo.add(12,"hello"));
		System.out.println(smo.add(12.45, 12));
		
	}

}

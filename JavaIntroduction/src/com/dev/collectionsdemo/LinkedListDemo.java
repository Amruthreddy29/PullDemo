package com.dev.collectionsdemo;
import java.util.*;
public class LinkedListDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<String> lstr=new LinkedList<>();
		lstr.add("James");
		lstr.addFirst("Smith");
		lstr.addLast("Var");
		System.out.println(lstr);
		List<Employee> llEmp=new LinkedList<>();
		Employee emp1= new Employee(101,"Smith",25,250000.00);
		Employee emp2= new Employee(102,"Smithy",25,250000.00);
		Employee emp3= new Employee(103,"Smitha",25,250000.00);
		llEmp.add(emp1);
		llEmp.add(emp2);
		llEmp.add(emp3);
		System.out.println(llEmp);
		Iterator<Employee> it=llEmp.iterator();
		while(it.hasNext()) {
			Employee next=it.next();
			System.out.println(next.id);
			System.out.println(next.age);
			System.out.println(next.salary);
			System.out.println(next.name);
		}

	}

}

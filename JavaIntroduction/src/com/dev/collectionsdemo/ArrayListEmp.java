package com.dev.collectionsdemo;
import java.util.*;
public class ArrayListEmp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayList<Employee> arrEmp=new ArrayList<>();
		Employee emp1= new Employee(101,"Smith",25,250000.00);
		Employee emp2= new Employee(102,"Smithy",25,250000.00);
		Employee emp3= new Employee(103,"Smitha",25,250000.00);
		arrEmp.add(emp1);
		arrEmp.add(emp2);
		arrEmp.add(emp3);
		System.out.println(arrEmp);
		Iterator<Employee> it=arrEmp.iterator();
		while(it.hasNext()) {
			Employee next=it.next();
			System.out.println(next.id);
			System.out.println(next.age);
			System.out.println(next.salary);
			System.out.println(next.name);

		}
	}

}

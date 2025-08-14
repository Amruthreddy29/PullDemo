package com.dev.collectionsdemo;
import java.util.*;
public class CollectionsClassDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayList<Employee> alEmp=new ArrayList();
		Employee emp1= new Employee(101,"Smith",25,250000.00);
		Employee emp2= new Employee(102,"Smithy",25,250000.00);
		Employee emp3= new Employee(103,"Smitha",25,250000.00);
		alEmp.add(emp1);
		alEmp.add(emp2);
		alEmp.add(emp3);
		System.out.println(alEmp);
		Iterator<Employee> it=alEmp.iterator();
		while(it.hasNext()) {
			Employee next=it.next();
			System.out.println(next.id);
			System.out.println(next.age);
			System.out.println(next.salary);
			System.out.println(next.name);
		}
		Comparator <Employee> comp=new Comparator<Employee>()
				{

					@Override
					public int compare(Employee o1, Employee o2) {
						return(o1.getEmpName().compareTo(o2.getEmpName()));
					}
			
				};
		Collections.sort(alEmp,comp);
		for(Employee emp:alEmp) {
			System.out.println(emp.getEmpName());
			System.out.println("------------");
		}
	}

}

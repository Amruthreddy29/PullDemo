package com.dev.objectclassdemo;

public class Student {
	
	private int sid;
	private String sname;
	private String branch;
	private double cgpa;
	
	public Student(int sid, String sname, String branch, double cgpa) {
//		super();
		this.sid = sid;
		this.sname = sname;
		this.branch = branch;
		this.cgpa = cgpa;
	}

	@Override
	public boolean equals(Object o) {
		if (this == o) return true;
        if (o == null) return false;
        if (this.getClass() != o.getClass()) return false;
        Student stu = (Student) o;
        return sid == stu.sid 
          && (sname.equals(stu.sname) 
          && branch.equals(stu.branch))
          && cgpa==stu.cgpa;
	}
	
	@Override
	public int hashCode() {
		return this.sid;
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Student s1=new Student(101,"James","IT",7.5);
		Student s2=new Student(102,"Smith","cse",8.8);
		Student s3=new Student(101,"James","IT",7.5);
		System.out.println(s1.equals(s3));
		System.out.println(s1.hashCode());
		System.out.println(s1.equals(s2));
		

	}

}

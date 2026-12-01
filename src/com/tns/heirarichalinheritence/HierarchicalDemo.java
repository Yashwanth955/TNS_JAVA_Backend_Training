package com.tns.heirarichalinheritence;

public class HierarchicalDemo {

	public static void main(String[] args) {
		Person p1 = new Person();
		System.out.println("-----details of person-------");
		System.out.println(p1);
		Person p;
		Employee e = new Employee();
		Student s = new Student();
		
		p= new Employee("arkesh","bangalore",101,12345,"cse");
		p= new Student("ravi","mumbai", "5th",10.56f);
		
		
		
		

	}

}
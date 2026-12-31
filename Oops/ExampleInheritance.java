package Oops;
//Single, Multilevel & Hierarchical Inheritance
//Build Person → Employee → Manager hierarchy using super() constructor chaining
//super() calls the immediate parent class
class Person{
	String name;
	int age;
	Person(String name,int age){
		this.name=name;
		this.age=age;
		System.out.println("Person constructor called");
	}
}
class Employee extends Person{
	//from parent class constructor cannot be inherited
	//using super() it can be done
	int emp_id;
	double salary;
	Employee(String name,int age,int emp_id,double salary){
		super(name,age); //super() calls the parent class constructor
		this.emp_id=emp_id;
		this.salary=salary; 
		System.out.println("Employee constructor called");
	}
}
class Manager extends Employee{
	String dept; 
	Manager(String name,int age,int emp_id,double salary,String dept){
		super(name,age,emp_id,salary);
		this.dept=dept;
		System.out.println("Manager constructor called");
	}
	void display() {
		System.out.println("Name: " + name);
		System.out.println("Age: " + age);
		System.out.println("Employee ID: " + emp_id);
		System.out.println("Salary: " + salary);
		System.out.println("Department: " + dept);
	}
}
public class ExampleInheritance {
	public static void main(String[] args) {
		Manager m=new Manager("Nandhana",20,203,1000000,"CSE");
		m.display();	

	}

}

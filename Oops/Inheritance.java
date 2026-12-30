package Oops;
//Inheritance is that one class acquires the properties(variables) and behaviors(methods) of another class.
//code reusability,easy maintenance,avoid code duplication
//Types - single ,multilevel,hierarchical,multiple and hybrid inheritance
//java doesn't support multiple inheritance but supports using interface

class Animal{ //this is called as superclass
	void eat() {
		System.out.println("Animal is eating");
	}
}
class Dog extends Animal{ //this is called as subclass
	//extends keyword used to access from another class
	void bark() {
		System.out.println("Dog is barking");
	}
	
}
public class Inheritance {

	public static void main(String[] args) {
		Dog d=new Dog();
		d.eat();
		d.bark();
		//child class can access all methods and variable from parent class
		//nut parent class only use its methods and variable

	}

}

package Oops;

//Class - blueprint for creating a object.using class multiple object can be created
//object - instance of class.It must have properties and behavior
		
class Car {
	//properties - variable
	//behavior - methods
	String colour="Black";
	int speed=0;
	void accelerate() {
		speed=speed+20;
	}
	void brake() {
		speed=0;
	}
	void display() {
		System.out.println("Colour:"+colour);
		System.out.println("Speed:"+speed);
	}
}
public class ClassObject{
	public static void main(String[] args) {
		Car c1=new Car(); //object created using the class
		c1.display();
		c1.accelerate();
		c1.display();
		c1.brake();
		c1.display();
	}
}

		

	
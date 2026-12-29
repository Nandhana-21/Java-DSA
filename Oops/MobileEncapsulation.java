package Oops;
//Mobile: Create private variables brand, model and price. Use getters and setters.

class Mobile{
	private String brand;
	private String model;
	private double price;
	public void setData(String b,String m,double p) {
		this.brand=b;
		this.model=m;
		this.price=p;
	}
	
	public void display() {
		System.out.println("Brand:"+brand+" Model:"+model+" Price:"+price); 
	}
}
public class MobileEncapsulation {

	public static void main(String[] args) {
		Mobile m=new Mobile();
		m.setData("Oneplus","Ce3",20000);
		m.display();

	}

}

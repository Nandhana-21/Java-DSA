package Oops;

class Stud{
	private int rollno;
	private String name;
	//for setting data method is used
	public void setData(int r,String n) {
		rollno=r;
		name=n;
	}
	public void display() {
		System.out.println("Roll No:"+rollno);
		System.out.println("Name:"+name);
	}
	
}
public class SetData {

	public static void main(String[] args) {
		Stud s=new Stud();
		s.setData(101,"Nandhana");
		s.display();

	}

}

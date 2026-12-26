package TwoDArray;


public class Inverse {

	public static void main(String[] args) {
		double a=1,b=2;
		double c=3,d=4;
		double determinant=(a*d)-(b*c);
		if(determinant==0) {
			System.out.println("Inverse doesn't exist");
			return;
		}
		else {
			System.out.println("Inverse exists");
			System.out.println(d/determinant+" "+(-b/determinant));
			System.out.println(-c/determinant+" "+a/determinant);
		}
		

	}

}

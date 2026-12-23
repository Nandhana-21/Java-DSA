package Patterns;

public class HollowRectanglePattern {

	public static void main(String[] args) {
		System.out.println("Hollow Rectangle");
		int rows=6;
		int cols=5;
		for(int i=1;i<=rows;i++) {
			for(int j=1;j<=cols;j++) {
				if(i==1 || i==rows || j==1 || j==cols)
					System.out.print("*");
				else
					System.out.print(" ");
			}
			System.out.println();
		}

	}

}

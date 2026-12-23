package Patterns;


public class HalfDiamondStarPattern {

	public static void main(String[] args) {
		System.out.println("Half Diamond Star");
		//upper half
		for(int i=1;i<=4;i++) {
			for(int j=1;j<=i;j++) {
				System.out.print("*");
			}
			System.out.println();
		}
		
		//lower half
		for(int i=4-1;i>=1;i--) {
			for(int j=1;j<=i;j++) {
				System.out.print("*");
			}
			System.out.println();
		}
	}

}

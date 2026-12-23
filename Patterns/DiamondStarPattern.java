package Patterns;

public class DiamondStarPattern {

	public static void main(String[] args) {
		System.out.println("Diamond Star Pattern");
		int n=4;
		//upper half
		for(int i=1;i<=n;i++) { //rows
			for(int j=1;j<=n-i;j++) {  //space
				System.out.print(" ");
			}
			for(int j=1;j<=2*i-1;j++) { 
				System.out.print("*");
			}
			System.out.println();
		}
		 
		//lower half
		for(int i=n-1;i>=1;i--) { //rows
			for(int j=1;j<=n-i;j++) {  //space
				System.out.print(" ");
			}
			for(int j=1;j<=2*i-1;j++) { 
				System.out.print("*");
			}
			System.out.println();
		}
		

	}

}

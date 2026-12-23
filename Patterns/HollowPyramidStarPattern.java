package Patterns;

public class HollowPyramidStarPattern {

	public static void main(String[] args) {
		System.out.println("Hollow Pyramid Star");
		int n=4;
		for(int i=1;i<=n;i++) { //rows
			for(int j=1;j<=n-i;j++) { //spaces
				System.out.print(" ");
			}
			for (int j=1;j<=2*i-1;j++) { //star
                if (j==1|| j==2*i-1 || i==n) { //here we gave these for checking first and last position,after last row
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }
			System.out.println();
		} 
	}
}

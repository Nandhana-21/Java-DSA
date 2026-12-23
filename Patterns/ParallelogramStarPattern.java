package Patterns;

public class ParallelogramStarPattern {

	public static void main(String[] args) {
		System.out.println("Parallelogram Star");
		int l=4;
		int b=6;
		for(int i=l;i>=1;i--) { //rows
			for(int j=1;j<i;j++) { //space
				System.out.print(" ");
			}
			for(int k=1;k<=b;k++) { //stars
				System.out.print("*");
			}
			System.out.println();
		}
		
	}

}

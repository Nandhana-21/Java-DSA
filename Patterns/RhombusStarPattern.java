package Patterns;

public class RhombusStarPattern {

	public static void main(String[] args) {
		System.out.println("Rhombus Star");
		for(int i=1;i<=4;i++) { //rows
			for(int k=1;k<i;k++) { //space
				System.out.print(" ");
			}
			for(int j=1;j<=4;j++) { //stars
				System.out.print("*");
			}
			System.out.println();
		}

	}

}

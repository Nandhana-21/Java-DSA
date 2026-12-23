package Patterns;


public class MirroredRhombusStarPattern {

	public static void main(String[] args) {
		System.out.println("Mirrored Rhombus Star");
		for(int i=4;i>=1;i--) { //rows
			for(int j=1;j<i;j++) { //space
				System.out.print(" ");
			}
			for(int k=1;k<=4;k++) { //stars
				System.out.print("*");
			}
			System.out.println();
		}

	}

}

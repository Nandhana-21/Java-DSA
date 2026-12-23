package Patterns;

public class BasicIncreTrianglePatternInitialised {

	public static void main(String[] args) {
		System.out.println("Basic incrementing Triangle Pattern initialised = 3");
		int n=3;
		for(int i=n;i>=0;i--) {
			for(int j=0;j<=i;j++) {
				System.out.print(n+i);
			}
			System.out.println();
		}
	}

}

package Patterns;


public class InternalVarsitySquare {

	public static void main(String[] args) {
		int n=3;
		for(int i=0;i<=n;i++) {
			for(int j=0;j<n;j++) {
				if(i==0 || i==n || j==0 || j==n-1) {
					System.out.print(n);
				}
				else {
					System.out.print(i);
				}
			}
			System.out.println();
		}

	}

}

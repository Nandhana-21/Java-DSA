package myprjct;

public class loop {
	public static void  main(String[] args) {
		System.out.println("For Loop");
		for(int i=1;i<=5;i++) {
			System.out.println(i);
		}
		
		System.out.println("While Loop");
		int l=1;
		while(l<=5) {
			System.out.println(l+" ");
		    l++;
		}
		
		
		System.out.println("Nested Loop");
		for(int i=1;i<=5;i++) {
			for(int j=1;j<=i;j++) {
				System.out.print("*"+" ");
			}
			System.out.println();
		}
		
		System.out.println("Triangle pattern");
		for(int i=1;i<=5;i++) { //rows
			for(int j=1;j<=5-i;j++) { //space
				System.out.print(" ");
			}
			for(int k=1;k<=2*i-1;k++) { //stars
				System.out.print("*");
			}
			System.out.println();
		}
		
		System.out.println("Number triangle ");
		for(int i=1;i<=5;i++) {
			for(int j=1;j<=i;j++) {
				System.out.print(i+" ");
			}
			System.out.println();
		}
	
		

	}
}

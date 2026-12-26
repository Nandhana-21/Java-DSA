package TwoDArray;

import java.util.Scanner;

public class AdditionSubtraction {
	public static void main(String[] args) {
		Scanner sc =new Scanner(System.in);
		System.out.print("Array A:");
		int a[][]=new int[2][2];
		for(int i=0;i<a.length;i++) { //rows
			for(int j=0;j<a.length;j++) {  //columns
				a[i][j]=sc.nextInt();
			}
		} 
		System.out.print("Array B:");
		int b[][]=new int[2][2];
		for(int i=0;i<b.length;i++) { //rows
			for(int j=0;j<b.length;j++) {  //columns
				b[i][j]=sc.nextInt();
			}
		} 
		
		System.out.println("Addition");
		int c[][]=new int[2][2];
		for(int i=0;i<c.length;i++) { //rows
			for(int j=0;j<c.length;j++) {  //columns
				c[i][j]=a[i][j]+b[i][j];
			}
		} 
		for(int i=0;i<c.length;i++) { //rows
			for(int j=0;j<c.length;j++) {  //columns
				System.out.print(c[i][j]+" ");
			}
			System.out.println();
		}
		
		System.out.println("Subtraction");
		int d[][]=new int[2][2];
		for(int i=0;i<d.length;i++) { //rows
			for(int j=0;j<d.length;j++) {  //columns
				d[i][j]=a[i][j]-b[i][j];
			}
		} 
		for(int i=0;i<d.length;i++) { //rows
			for(int j=0;j<d.length;j++) {  //columns
				System.out.print(d[i][j]+" ");
			}
			System.out.println();
		}
	}
}

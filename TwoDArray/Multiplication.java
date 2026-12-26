package TwoDArray;


import java.util.Scanner;

public class Multiplication {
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
		
		int c[][]=new int[2][2];
		for(int i=0;i<c.length;i++) { //rows
			for(int j=0;j<c.length;j++) {  //columns
				for(int k=0;k<c.length;k++) {
					c[i][j]+=a[i][k]*b[k][j]; 
				}   
			}
		} 
		for(int i=0;i<c.length;i++) { //rows
			for(int j=0;j<c.length;j++) {  //columns
				System.out.print(c[i][j]+" ");
			}
			System.out.println();
		}
	}
}

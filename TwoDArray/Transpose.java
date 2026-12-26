package TwoDArray;


import java.util.Scanner;

public class Transpose {

	public static void main(String[] args) {
		Scanner sc =new Scanner(System.in);
		System.out.print("Array A:");
		int a[][]=new int[3][3];
		for(int i=0;i<a.length;i++) { //rows
			for(int j=0;j<a.length;j++) {  //columns
				a[i][j]=sc.nextInt();
			}
		} 
		for(int j=0;j<a.length;j++) {
			for(int  i=0;i<a.length;i++) {
				System.out.print(a[i][j]+" ");
			}
			System.out.println();
		}

	}

}

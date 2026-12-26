package TwoDArray;

import java.util.*;
public class Basic2D {
	public static void main(String[] args) {
		System.out.println("2D array input from user");
		Scanner sc =new Scanner(System.in);
		int narr[][]=new int[3][3];
		for(int i=0;i<narr.length;i++) { //rows
			for(int j=0;j<narr.length;j++) {  //columns
				narr[i][j]=sc.nextInt();
			}
		} 
		
		for(int i=0;i<narr.length;i++) { //rows
			for(int j=0;j<narr.length;j++) {  //columns
				System.out.print(narr[i][j]+" ");
			}
			System.out.println();
		}
		
		System.out.println("2D array with already inputs declared");
		int arr[][]= { {1,2,3},{4,5,6},{7,8,9}};
		for(int i=0;i<arr.length;i++) { //rows
			for(int j=0;j<arr.length;j++) {  //columns
				System.out.print(arr[i][j]+" ");
			}
			System.out.println();
		}
		
		
	}
}

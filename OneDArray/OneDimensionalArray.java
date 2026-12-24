package OneDArray;
import java.util.*;
public class OneDimensionalArray {

	public static void main(String[] args) {
		//print Array elements
		int arr[]= {10,20,30,40,50};
		System.out.println("Displaying the Array with values already stored");
		for(int i=0;i<arr.length;i++) {
			System.out.println(arr[i]+" ");
		}
		System.out.println("Printing specific array element:"+arr[2]);
		
		//getting input from user
		Scanner sc =new Scanner(System.in);
		int newArr[]=new int[5];
		System.out.println("Give Input:");
		for(int i=0;i<newArr.length;i++) {
			newArr[i]=sc.nextInt();
		}
		System.out.println("Array elements:");
		for(int i=0;i<newArr.length;i++) {
			System.out.print(newArr[i]+" ");
		}
		
	}
 
}

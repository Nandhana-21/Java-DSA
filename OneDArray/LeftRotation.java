package OneDArray;
import java.util.Scanner;

public class LeftRotation {

	public static void main(String[] args) {
		Scanner sc =new Scanner(System.in);
		System.out.print("Left Rotation:");
		int k=sc.nextInt();
		int arr[]= {1,2,3,4,5};
		int n=arr.length;
		for(int i=0;i<k;i++) {
			int first=arr[0];
			for(int j=0;j<n-1;j++) {
				arr[j]=arr[j+1];
			}
			arr[n-1]=first;
		}
		for(int i=0;i<n;i++) {
			System.out.print(arr[i]+" ");
		}
	}

}

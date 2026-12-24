package OneDArray;
import java.util.Scanner;

public class RightRotation {

	public static void main(String[] args) {
		Scanner sc =new Scanner(System.in);
		System.out.print("Right Rotation:");
		int k=sc.nextInt();
		int arr[]= {1,2,3,4,5};
		int n=arr.length;
		for(int i=0;i<k;i++) {
			int last=arr[n-1];
			for(int j=n-1;j>0;j--) {
				arr[j]=arr[j-1];
			}
			arr[0]=last;
		}
		for(int i=0;i<n;i++) {
			System.out.print(arr[i]+" ");
		}

	}

}

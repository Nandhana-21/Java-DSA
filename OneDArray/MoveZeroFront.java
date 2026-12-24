package OneDArray;
public class MoveZeroFront {

	public static void main(String[] args) {
		System.out.println("Moving Zeroes to End of an Array");
		int arr[]= {0,10,0,3,5,0,7};
		int j=arr.length-1;
		for(int i=arr.length-1;i>=0;i--) {
			if(arr[i]!=0) {
				int temp=arr[i];
				arr[i]=arr[j];
				arr[j]=temp;
				j--;
			} 
		}
		for(int i=0;i<arr.length;i++) {
			System.out.print(arr[i]+" ");
		}
		

	}

}

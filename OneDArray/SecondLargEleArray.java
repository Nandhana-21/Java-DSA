package OneDArray;
public class SecondLargEleArray {

	public static void main(String[] args) {
		int arr[]= {10,20,50,35,29};
		int max=arr[0];
		int second=arr[0];
		for(int i=1;i<arr.length;i++) {
			if(arr[i]>max) {
				second=max;
				max=arr[i];
			}
			else if(arr[i]>second){
				second=arr[i];
			}
		}
		System.out.println("Second Largest Element:"+second);
	}

}

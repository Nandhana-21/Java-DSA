package OneDArray;
public class SecondSmallest {

	public static void main(String[] args) {
		int arr[]= {75,24,50,35,29};
		int min=arr[0];
		int second=arr[1];
		for(int i=1;i<arr.length;i++) {
			if(arr[i]<min) {
				second=min;
				min=arr[i];
			}
			else if(arr[i]<second && arr[i]>min){
				second=arr[i];
			} 
		}
		System.out.println("Second Smallest Element:"+second);

	}

}

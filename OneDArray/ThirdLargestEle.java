package OneDArray;
public class ThirdLargestEle {

	public static void main(String[] args) {
		int arr[]= {55,2,98,56,35,48};
		int max=arr[0];
		int second=arr[0];
		int third=arr[0];
		for(int i=1;i<arr.length;i++) {
			if(arr[i]>max) {
				third=second;
				second=max;
				max=arr[i];
			}else if(arr[i]>second && arr[i]<max) {
				third=second;
				second=arr[i];
			}else if(arr[i]>third && arr[i]<second) {
				third=arr[i];
			}
		}
		System.out.println(third);
	

	}

}

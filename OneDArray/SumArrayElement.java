package OneDArray;
public class SumArrayElement {

	public static void main(String[] args) {
		//print Array elements
		int arr[]= {10,20,30,40,50};
		int sum=0;
		for(int i=0;i<arr.length;i++) {
			sum+=arr[i];
		}
        System.out.println(sum);
	}

}

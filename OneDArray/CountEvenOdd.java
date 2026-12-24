package OneDArray;
public class CountEvenOdd{
    public static void main(String[] args){
        int arr[]={10,56,35,47,50};
        int countEven=0;
        int countOdd=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]%2==0)
                countEven++;
            else
                countOdd++;
        }
        System.out.println("No of Even Numbers:"+countEven);
        System.out.println("No of Odd Numbers:"+countOdd);
    }
}
package OneDArray;

public class MarksAscendingOrder {

	public static void main(String[] args) {
		int[] marks = {85, 90, 45, 78, 95};
		for(int i=0;i<marks.length;i++) {
			for(int j=i+1;j<marks.length;j++) {
				if(marks[i]>marks[j]) { 
					int temp=marks[i];
					marks[i]=marks[j];
					marks[j]=temp;
				}
			}
		}
		for(int i=0;i<marks.length;i++) {
			System.out.print(marks[i]+" ");
		}
	}

}

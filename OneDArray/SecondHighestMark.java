package OneDArray;

public class SecondHighestMark {

	public static void main(String[] args) {
		int[] marks = {85, 90, 45, 78, 95};
		int first=marks[0];
		int second=marks[0];
		for(int i=1;i<marks.length;i++) {
			if(marks[i]>first) {
				second=first;
				first=marks[i];
			}
			else if(marks[i]>second && marks[i]<first) {
				second=marks[i];
			}
		}
		System.out.println("Second Highest Mark:"+second);

	}

}

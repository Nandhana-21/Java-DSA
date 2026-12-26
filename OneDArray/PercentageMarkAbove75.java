package OneDArray;

public class PercentageMarkAbove75 {

	public static void main(String[] args) {
		// Find the percentage of marks above 75
		//Percentage =(count/total no of marks)x100
		int[] marks = {85, 90, 45, 78, 95};
		double count=0;
		for(int i=0;i<marks.length;i++) {
			if(marks[i]>75) {
				count++;
			}
		}
		double percentage =  count / marks.length * 100;
		System.out.println("Percentage of marks above 75 : "+percentage+"%");
	}

}

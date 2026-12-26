package OneDArray;
public class StudentsScoredAbove50 {

	public static void main(String[] args) {
		int[] marks = {85, 90, 45, 78, 95};
		int count=0;
		for(int i=0;i<marks.length;i++) {
			if(marks[i]>50) {
				count++;
			}
		}
		System.out.println("Students Scored Above 50 : "+count);

	}

}

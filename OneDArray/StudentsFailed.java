package OneDArray;
public class StudentsFailed {

	public static void main(String[] args) {
		// scored below 35 are fail
		int[] marks = {25, 90, 45, 30, 95};
		int count=0;
		for(int i=0;i<marks.length;i++) {
			if(marks[i]<35) {
				count++;
			}
		}
		System.out.println("Students who are fail:"+count);

	}

}

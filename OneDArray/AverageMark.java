package OneDArray;
public class AverageMark {

	public static void main(String[] args) {
		int[] marks = {85, 90, 45, 78, 95};
		double sum=0;
		for(int i=0;i<marks.length;i++) {
			sum=sum+marks[i];
		}
		double avg=sum/marks.length;
		System.out.println("Average:"+avg);

	}

}

package OneDArray;

public class DiffHighestLowestMark {

	public static void main(String[] args) {
		int[] marks = {85, 90, 45, 78, 95};
		int highest = marks[0];
		int lowest = marks[0];
		for(int i = 1; i < marks.length; i++) {
		    if(marks[i] > highest) {
		        highest = marks[i];
		    }

		    if(marks[i] < lowest) {
		        lowest = marks[i];
		    }
		}
		int diff=highest - lowest;
		System.out.println("Difference between highest and lowest mark:"+diff);

	}

}

public class StringWithMoreThanFiveChar {

	public static void main(String[] args) {
		String[] words = {"Apple", "Ball", "Orange", "Umbrella", "Cat"};
        int count=0;
        for(int i=0;i<words.length;i++) {
        	if(words[i].length()>5) {
        		count++;
        	}
        }
        System.out.println(count);

	}

}

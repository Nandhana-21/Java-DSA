public class LongestShortestString {

	public static void main(String[] args) {
		String[] words = {"Apple", "Ball", "Orange", "Umbrella", "Cat"};
		int max=words[0].length();
		int min=words[0].length();
		String l=words[0];
		String s=words[0];
		for(int i=1;i<words.length;i++) {
			int length=words[i].length();
			if(length>max) {
				max=length;
				l=words[i];
			}
			else if(length<min) {
				min=length;
				s=words[i];
			}
		}
		System.out.println("Longest String:"+l);
		System.out.println("Shortest String:"+s);

	}

}

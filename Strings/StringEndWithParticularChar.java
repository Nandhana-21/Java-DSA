public class StringEndWithParticularChar {

	public static void main(String[] args) {
		String[] words = {"Apple", "Ball", "Orange", "Umbrella", "Cat"};
		int count=0;
		for(int i=0;i<words.length;i++) {
			char ch=Character.toLowerCase(words[i].charAt(words[i].length()-1));
			if(ch=='e') {
				count++;
			}
		}
		System.out.println(count);


	}
 
}
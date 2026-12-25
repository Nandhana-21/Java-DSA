public class StringStartWithVowel {

	public static void main(String[] args) {
		// Count Strings Starting with Vowels
		String[] words = {"Apple", "Ball", "Orange", "Umbrella", "Cat"};
        int count = 0;
        for (int i = 0; i < words.length; i++) {
            char ch = Character.toLowerCase(words[i].charAt(0));
            if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                count++;
            }
        }
        System.out.println(count);
		
	}

}

public class StringToUppercase {

	public static void main(String[] args) {
		String[] words = {"Apple", "Ball", "Orange", "Umbrella", "Cat"};
        for (int i = 0; i < words.length; i++) {
            words[i] = words[i].toUpperCase();
        }
        for (int i = 0; i < words.length; i++) {
            System.out.println(words[i]);
        }
	}

}

public class SearchParticularString {

	public static void main(String[] args) {
		String[] words = {"Apple", "Ball", "Dog", "Umbrella", "Cat"};
		String s="ball";
		for(int i=0;i<words.length;i++){
			if(words[i].equals(s)) {
				System.out.println("String is there");
				return;
			}
		}
		System.out.println("String is not there");


	}

}

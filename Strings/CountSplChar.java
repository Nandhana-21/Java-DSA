public class CountSplChar {

	public static void main(String[] args) {
		String s="he$ijb%@123";
		String digit=s.replaceAll("[a-zA-Z0-9]","");
		System.out.println(digit.length());
	}

}

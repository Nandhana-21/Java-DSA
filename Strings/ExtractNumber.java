public class ExtractNumber {

	public static void main(String[] args) {
		String s="Hello1234";
		String result=s.replaceAll("\\D",""); //replaces all non digits
        System.out.println(result);

	}

}

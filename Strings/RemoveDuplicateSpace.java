public class RemoveDuplicateSpace {

	public static void main(String[] args) {
		String s="Hello   World";
		String result=s.replaceAll("\\s",""); //removes white spaces
        System.out.println(result);

	}

}

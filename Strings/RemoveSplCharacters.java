package myprjct;

public class RemoveSplCharacters {

	public static void main(String[] args) {
		String s="Hello@123#Java";
		//special characters are removed
		//^ --> not used for replacing everything other than it 
		String result=s.replaceAll("[^a-zA-Z0-9]","");
        System.out.println(result);
	}

}

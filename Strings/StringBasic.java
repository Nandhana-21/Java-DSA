package myprjct;

public class StringBasic {

	public static void main(String[] args) {
		String s="Nandhu";
		System.out.println(s.length()); //finding the length
		System.out.println(s.charAt(0)); //takes the character  at the particular index
		for(int i=0;i<s.length();i++) {
			System.out.println(s.charAt(i));
		}
		
		String str="Nandhana";
		System.out.println(str.substring(1,4)); //takes a part of string with start and end index
		System.out.println(str.substring(4)); //one start index is given
        System.out.println(str.indexOf("dha")); //returns the index
        System.out.println(str.indexOf("sm"));  //returns -1 if it is not there
        
        String st="Java,Python,SQL";  //value to be split is given in " "
        String arr[]=st.split(",");  //to store separated value we sue array
        for(int i=0;i<arr.length;i++) {
        	System.out.println(arr[i]);
        }
        
        String s1=new String("Java");
        String s2=new String("Java");
        System.out.println(s1==s2); //to check whether they are same object 
        System.out.println(s1.equals(s2)); //to check whether both string have same value
        
	}

}

import java.util.*;
public class CountDigitInString {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        int count = 0;
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) >= '0' && s.charAt(i) <= '9') {
                count++;
            }
        }
        System.out.println(count);
        
        //using regular expression
        String digits = s.replaceAll("[^0-9]", "");

        System.out.println(digits.length());
    }
}




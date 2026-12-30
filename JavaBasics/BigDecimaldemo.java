package JavaBasics;
import java.math.BigDecimal;
import java.math.RoundingMode;
public class BigDecimaldemo {

	public static void main(String[] args) {
		 BigDecimal num = new BigDecimal("12.341");

	     BigDecimal result = num.setScale(2, RoundingMode.HALF_UP);

	     System.out.println(result);
	}

}
 
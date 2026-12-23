package DateAndTime;
import java.time.*;
import java.time.format.*;
public class FormatDate {

	public static void main(String[] args) {
		LocalDate date=LocalDate.now();
		DateTimeFormatter f=DateTimeFormatter.ofPattern("dd-MM-yyyy");
		System.out.println(date.format(f));

		
		DateTimeFormatter d=DateTimeFormatter.ofPattern("dd-MMM-yyyy");
		System.out.println(date.format(d));

	}

}

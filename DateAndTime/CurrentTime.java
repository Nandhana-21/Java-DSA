package DateAndTime;
import java.time.*;  
import java.time.format.DateTimeFormatter;
public class CurrentTime {

	public static void main(String[] args) {
		LocalTime time=LocalTime.now();
		System.out.println(time);
		DateTimeFormatter f=DateTimeFormatter.ofPattern("h:mm:ss a");
		System.out.println(time.format(f));

	}

}

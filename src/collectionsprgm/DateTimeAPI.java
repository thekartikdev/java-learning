package collectionsprgm;
import java.time.*;

public class DateTimeAPI {

	public static void main(String[] args) {
		
		LocalDate date = LocalDate.now();
		System.out.println(date);
		
		LocalTime time = LocalTime.now();
		System.out.println(time);
		
		int dd = date.getDayOfMonth();
		int mm = date.getMonthValue();
		int yy = date.getYear();
		
		System.out.println(dd + "  " + mm + "  " + yy);
		System.out.printf("\n %d-%d-%d", dd,mm,yy);

		int h = time.getHour();
		int m = time.getMinute();
		int s = time.getSecond();
		int n = time.getNano();
		
		System.out.printf("\n%d:%d:%d:%d", h,m,s,n);
		
		LocalDateTime dt = LocalDateTime.of(2007, Month.MARCH, 27, 1,34);
		System.out.println(dt);
		
		ZoneId zone = ZoneId.systemDefault();
		System.out.println(zone);
		
		ZoneId zone1 = ZoneId.of("America/Los_Angeles");
		ZonedDateTime zt = ZonedDateTime.now(zone1);
		System.out.println(zt);
		
	}

}

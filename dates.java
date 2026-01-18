import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;

public class dates {

	public static void main(String[] args) {
		
		DateTimeFormatter dtf01 = DateTimeFormatter.ofPattern("dd/MM/yyyy");
		//DateTimeFormatter dtf02 = DateTimeFormatter.ofPattern("YYYY.MM.DD HH24:MI:SS");
		DateTimeFormatter dtf03 = DateTimeFormatter.ofPattern("dd/MM/YYYY HH:mm").withZone(ZoneId.systemDefault());
		DateTimeFormatter dtf04 = DateTimeFormatter.ISO_DATE_TIME;
		
		// TODO Auto-generated method stub
		LocalDate d01 = LocalDate.now();
		LocalDateTime d02 = LocalDateTime.now();
		Instant d03 = Instant.now();
		System.out.println("d01 : " + d01);
		System.out.println("d02 : " + d02);
		System.out.println("d03 : " + d03);
		
		//LocalDateTime d04 = LocalDateTime.parse(LocalDateTime.now().toString(), DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss.SSS"));
		LocalDate d05 = LocalDate.parse("20/07/2022", dtf01);
		
		System.out.println("-----------------------------");
		
		//System.out.println("d04 : " + d04);
		System.out.println("d05 : " + d05);
		
		LocalDate d06 = LocalDate.of(2025,  11, 12);
		LocalDateTime d07 = LocalDateTime.of(2025, 11, 12, 1, 30);
		
		System.out.println("-----------------------------");
		
		System.out.println("d06 : " + d06);
		System.out.println("d07 : " + d07);
		
		System.out.println("-----------------------------");
		
		LocalDate d08 = LocalDate.parse("2025-12-11");
		
		System.out.println("d08 : " + d08.format(dtf01));
		System.out.println("d08 : " + dtf01.format(d08));
		
		System.out.println("-----------------------------");
		
		//LocalDateTime d09 = LocalDateTime.parse("2025-12-11 08:53:01");
		
		//System.out.println("d09 : " + d09.format(dtf02));
		//System.out.println("d09 : " + dtf02.format(d09));
		
		System.out.println("-----------------------------");
		System.out.println("instant format : " + dtf03.format(d03));
		
		System.out.println("-----------------------------");
		LocalDate r1 = LocalDate.ofInstant(d03, ZoneId.systemDefault());
		LocalDate r2 = LocalDate.ofInstant(d03, ZoneId.of("Portugal"));
		System.out.println("LocalDate R1 : " + r1);
		System.out.println("LocalDate R2 : " + r2);
		
		System.out.println("-----------------------------");
		System.out.println("Year : " + d02.getYear());
		System.out.println("Month : " + d02.getMonthValue());
		System.out.println("Day : " + d02.getDayOfMonth());
	}

}

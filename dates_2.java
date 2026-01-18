import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.TimeZone;

public class dates_2 {

	public static void main(String[] args) throws ParseException {
		// TODO Auto-generated method stub
		
		SimpleDateFormat sdf01 = new SimpleDateFormat("yyyy.MM.dd");
		SimpleDateFormat sdf02 = new SimpleDateFormat("yyyy.MM.dd HH:mm:ss");
		
		SimpleDateFormat sdf03 = new SimpleDateFormat("dd/MM/yyyy");
		SimpleDateFormat sdf04 = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
		
		SimpleDateFormat sdf05 = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
		sdf05.setTimeZone(TimeZone.getTimeZone("GMT"));
		
		Date d01 = sdf01.parse("2025.11.15");
		Date d02 = sdf02.parse("2025.11.15 15:11:23");
		Date d03 = sdf03.parse("15/12/2025");
		Date d04 = sdf04.parse("15/11/2025 15:15:14");
		
		System.out.println(d01);
		System.out.println(d02);
		System.out.println(d03);
		System.out.println(d04);
		
		System.out.println(" ************** Convertendo para o formato ************** ");
		
		System.out.println("d01 : " + sdf01.format(d01));
		System.out.println("d02 : " + sdf02.format(d02));
		System.out.println("d03 : " + sdf03.format(d03));
		System.out.println("d04 : " + sdf04.format(d04));
		
		System.out.println(" ************** Convertendo para o formato - Actual Date ************** ");
		
		// Date actual_day = new Date();
		Date actual_day = new Date(System.currentTimeMillis());
		
		System.out.println("Actual Day - First Format : " + sdf01.format(actual_day));
		System.out.println("Actual Day - Second Format : " + sdf02.format(actual_day));
		System.out.println("Actual Day - Third Format : " + sdf03.format(actual_day));
		System.out.println("Actual Day - Fourth Format : " + sdf04.format(actual_day));
		
		System.out.println(" ************** Calender - Actual Date ************** ");
		
		Date actual_day_cal = new Date(System.currentTimeMillis());
		Calendar cal = Calendar.getInstance();
		cal.setTime(actual_day_cal);
		cal.add(Calendar.HOUR_OF_DAY, 4);
		actual_day_cal = cal.getTime();
		
		int minutes = cal.get(Calendar.MINUTE);
		int hours = cal.get(Calendar.HOUR);
		
		System.out.println("Date Today plus 4 hours (Using Calendar) : " + sdf02.format(actual_day_cal));
		System.out.println("Hours : " + hours);
		System.out.println("Minutes : " + minutes);
	}

}

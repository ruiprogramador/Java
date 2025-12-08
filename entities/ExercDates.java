package entities;

import java.time.Duration;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.temporal.ChronoUnit;

public class ExercDates {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		LocalDate d01 = LocalDate.now();
		LocalDateTime d02 = LocalDateTime.now();
		Instant d03 = Instant.now();
		ZonedDateTime d04 = d03.atZone(ZoneId.systemDefault());
		
		System.out.println("D01 : " + d01);
		System.out.println("D02 : " + d02);
		System.out.println("D03 : " + d03);
		
		System.out.println(" ---------------------------------------- ");
		
		LocalDate previousWeek = d01.minusWeeks(1);
		LocalDateTime yesterday = d02.minusDays(1);
		LocalDateTime previousMonth = d02.minusMonths(1);
		
		System.out.println("Previous Week : " + previousWeek);
		System.out.println("Yesterday : " + yesterday);
		System.out.println("Previous Month : " + previousMonth);
		
		System.out.println(" ---------------------------------------- ");
		
		int duration_today_yesterday = d02.compareTo(yesterday);
		int duration_today_prev_mn = d02.compareTo(previousMonth);
		System.out.println("Duration Today <> Yesterday : " + duration_today_yesterday);
		System.out.println("Duration Today <> Prev Month : " + duration_today_prev_mn);
		
		System.out.println(" ---------------------------------------- ");
		
		LocalDate plusDys = d01.plusDays(22);
		LocalDateTime plusWks = d02.plusWeeks(7);
		LocalDateTime plusYrs = d02.plusYears(3);
		
		System.out.println("Next Days : " + plusDys);
		System.out.println("Next Weeks : " + plusWks);
		System.out.println("Next Years : " + plusYrs);
		
		System.out.println(" ---------------------------------------- ");
		
		ZonedDateTime pastWkInstant = d04.minus(7, ChronoUnit.WEEKS);
		ZonedDateTime pastMonthInstant = d04.minus(1, ChronoUnit.MONTHS);
		ZonedDateTime pastYearInstant = d04.minus(2, ChronoUnit.YEARS);
		
		System.out.println("Past Week Instant : " + pastWkInstant);
		System.out.println("Past Month Instant : " + pastMonthInstant);
		System.out.println("Past Year Instant : " + pastYearInstant);
		
		System.out.println(" ---------------------------------------- ");
		
		ZonedDateTime plusWkInstant = d04.plus(4, ChronoUnit.WEEKS);
		ZonedDateTime plusMonthInstant = d04.plus(1, ChronoUnit.MONTHS);
		ZonedDateTime plusYearInstant = d04.plus(1, ChronoUnit.YEARS);
		
		System.out.println("Plus Week Instant : " + plusWkInstant);
		System.out.println("Plus Month Instant : " + plusMonthInstant);
		System.out.println("Plus Year Instant : " + plusYearInstant);
		
		System.out.println(" ---------------------------------------- ");
		
		Duration dur01 = Duration.between(plusMonthInstant, plusYearInstant);
		Duration dur02 = Duration.between(previousWeek.atTime(0, 0), d02);
		
		System.out.println("Duration Year <> Month : " + dur01.toDays());
		System.out.println("Prev Week <> Now : " + dur02.toDays());
	}

}

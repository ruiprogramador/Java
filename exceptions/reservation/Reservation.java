package exceptions.reservation;

import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.Date;

public class Reservation {
	private Integer roomNr;
	private Date checkIn;
	private Date checkOut;
	private static DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");
	private static SimpleDateFormat sdtf = new SimpleDateFormat("dd/MM/yyyy");
	
	public Reservation(Integer roomNr, Date checkIn, Date checkOut) {
		// super();
		this.roomNr = roomNr;
		this.checkIn = checkIn;
		this.checkOut = checkOut;
	}

	public Integer getRoomNr() {
		return roomNr;
	}

	public void setRoomNr(Integer roomNr) {
		this.roomNr = roomNr;
	}

	public Date getCheckIn() {
		return checkIn;
	}

	/*public void setCheckIn(Date checkIn) {
		this.checkIn = checkIn;
	}*/

	public Date getCheckOut() {
		return checkOut;
	}

	/*public void setCheckOut(Date checkOut) {
		this.checkOut = checkOut;
	}*/
	
	@SuppressWarnings("deprecation")
	public Integer duration() {
		// return this.checkOut.getDate() - this.checkIn.getDate();
		/*
		 long diff = this.checkOut.getTime() - this.checkIn.getTime();
		 return TimeUnit.DAYS.convert(diff, TimeUnit.MILLISECONDS);
		*/
		return (int) ChronoUnit.DAYS.between(LocalDate.parse(sdtf.format(this.getCheckIn()), dtf), LocalDate.parse(sdtf.format(this.getCheckOut()), dtf));
	}
	
	@SuppressWarnings("deprecation")
	public void updateDates(Date checkIn, Date checkOut) {
		this.checkIn = checkIn;
		this.checkOut = checkOut;
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		int day_s = this.duration();
		sb.append("Reservation: "); sb.append("Room "); sb.append(this.getRoomNr()); sb.append(", ");
									sb.append("check-in:"); sb.append(sdtf.format(this.getCheckIn())); sb.append(", ");
									sb.append("check-out:"); sb.append(sdtf.format(this.getCheckOut())); sb.append(", ");
									sb.append(day_s);
									
		if(day_s > 1) {
			sb.append(" nights");
		}else {
			sb.append(" night");
		}
		return sb.toString();
	}
}

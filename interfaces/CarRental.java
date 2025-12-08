package interfaces;

import java.time.LocalDateTime;

public class CarRental {
	private LocalDateTime start;
	private LocalDateTime end;
	
	private Car car;
	private Invoice invoice;
	
	public CarRental(LocalDateTime start, LocalDateTime end, Car car /*, Invoice invoice*/) {
		// super();
		this.start = start;
		this.end = end;
		this.car = car;
		/*this.invoice = invoice;*/
	}

	public LocalDateTime getStart() {
		return start;
	}

	public void setStart(LocalDateTime start) {
		this.start = start;
	}

	public LocalDateTime getEnd() {
		return end;
	}

	public void setEnd(LocalDateTime end) {
		this.end = end;
	}
}

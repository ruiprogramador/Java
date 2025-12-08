package entities.exercises.orders;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Client {
	private String name;
	private String email;
	private LocalDate birthDate;
	
	// private static DateTimeFormatter dtf01 = DateTimeFormatter.ofPattern("YYYY.MM.DD hh:mm:ss");
	private static DateTimeFormatter dtf01 = DateTimeFormatter.ofPattern("yyyy.MM.dd");
	
	public Client(String name, String email, LocalDate birthDate) {
		this.name = name;
		this.email = email;
		this.birthDate = birthDate;
	}

	public String getEmail() {
		return this.email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getName() {
		return this.name;
	}

	public String getBirthDate() {
		// return birthDate;
		// return dtf01.format(this.birthDate);
		// return LocalDate.parse(this.birthDate, dtf01);
		return this.birthDate.format(dtf01);
	}
}

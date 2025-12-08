x	package entities.inheritance.second_exercise;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeFormatterBuilder;
import java.util.Date;

public class UsedProduct extends Product {
	private LocalDateTime manufactureDate;
	
	DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy.MM.dd");
	
	public UsedProduct(String name, Double price, LocalDateTime manufactureDate) {
		super(name, price);
		this.manufactureDate = manufactureDate;
	}
	
	public String getManufactureDate() {
		//return manufactureDate;
		return this.manufactureDate.format(dtf);
	}

	public void setManufactureDate(LocalDateTime manufactureDate) {
		this.manufactureDate = manufactureDate;
	}

	@Override 
	public String priceTag() {
		StringBuilder sb = new StringBuilder();
		sb.append(super.priceTag().replace("{0}", "(used)"));	
		sb.append("(Manufacture date:"); sb.append(this.getManufactureDate()); sb.append(")");
		return sb.toString();
	}
}

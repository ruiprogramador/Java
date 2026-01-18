package services;

import java.time.temporal.ChronoUnit;

import interfaces.CarRental;
import interfaces.Invoice;

public class RentalService {
	private Double priceDay;
	private Double priceHour;
	
	private TaxService taxService;
	
	public RentalService(Double priceDay, Double priceHour, TaxService taxService) {
		super();
		this.priceDay = priceDay;
		this.priceHour = priceHour;
		this.taxService = taxService;
	}

	public Double getPriceDay() {
		return priceDay;
	}

	public void setPriceDay(Double priceDay) {
		this.priceDay = priceDay;
	}

	public Double getPriceHour() {
		return priceHour;
	}

	public void setPriceHour(Double priceHour) {
		this.priceHour = priceHour;
	}

	/*public TaxService getTaxService() {
		return taxService;
	}

	public void setTaxService(TaxService taxService) {
		this.taxService = taxService;
	}*/
	
	public void processInvoice(CarRental carRental) {
		double hours = (double)((ChronoUnit.MINUTES.between(carRental.getStart(), carRental.getEnd())) / 60.0);
		double days = hours / 24.0;
		double basicPayment = 0;
		
		if(hours <= 12.0) {
			basicPayment = Math.ceil(hours) * this.getPriceHour();
		}else {
			basicPayment = Math.ceil(days) * this.getPriceDay();
		}
		double tax = taxService.tax(basicPayment);
		
		
		carRental.setInvoice(new Invoice(basicPayment, tax));
	}
}

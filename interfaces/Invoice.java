package interfaces;

public class Invoice {
	private Double basicPayment;
	private Double tax;
	
	public Invoice(Double basicPayment, Double tax) {
		// super();
		this.basicPayment = basicPayment;
		this.tax = tax;
	}

	public Double getBasicPayment() {
		return basicPayment;
	}

	public void setBasicPayment(Double basicPayment) {
		this.basicPayment = basicPayment;
	}

	public Double getTax() {
		return tax;
	}

	public void setTax(Double tax) {
		this.tax = tax;
	}
	
	public Double totalPayment() {
		return this.getTax() + this.getTax();
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("Basic Payment : "); sb.append(this.getBasicPayment()); sb.append("\n");
		sb.append("Tax : "); sb.append(this.getTax()); sb.append("\n");
		sb.append("Total Payment : "); sb.append(this.totalPayment());
		return sb.toString();
	}
}

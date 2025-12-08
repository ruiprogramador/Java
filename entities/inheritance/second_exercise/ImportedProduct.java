package entities.inheritance.second_exercise;

public class ImportedProduct extends Product {
	private Double customsFee;
	
	public ImportedProduct(String name, Double price, Double customsFee) {
		super(name, price);
		// TODO Auto-generated constructor stub
		this.customsFee = customsFee;
	}

	public Double getCustomsFee() {
		return customsFee;
	}

	public void setCustomsFee(Double customsFee) {
		this.customsFee = customsFee;
	}
	
	private double totalPrice() {
		return this.customsFee + this.getPrice();
	}
	
	@Override 
	public String priceTag() {
		StringBuilder sb = new StringBuilder();
		sb.append(super.priceTag().replace("{0}", " "));	
		sb.append("(Customs fee: $ "); sb.append(String.format(".2f", this.getCustomsFee())); sb.append(")");
		return sb.toString();
	}
}

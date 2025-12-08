package abstract_classes.second_exercise;

public class Physical extends Person {
	private Double health_payments;

	public Physical(String name, Double rent, Double health_payments) {
		super(name, rent);
		this.setHealth_payments(health_payments);
	}

	public Double getHealth_payments() {
		return health_payments;
	}

	public void setHealth_payments(Double health_payments) {
		this.health_payments = health_payments;
	}
	
	public double getNormalTaxes() {
		if(this.getRent() > 20000) {
			return this.getRent() * 0.25;
		}else {
			return this.getRent() * 0.15;
		}
	}
	public double getHealthTaxes() {
		return this.getHealth_payments() * 0.5;
	}

	@Override
	public double taxes() {
		return this.getNormalTaxes() - this.getHealthTaxes();
	}

	@Override
	public String toString() {
		String pai = super.toString();
		String filho = pai.replace("{0}", String.format("%.2f", this.taxes()));
		return filho;
	}
}

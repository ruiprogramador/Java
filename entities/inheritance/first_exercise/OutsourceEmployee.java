package entities.inheritance.first_exercise;

public class OutsourceEmployee extends Employee {
	
	private Double additionalCharge;
	
	public OutsourceEmployee(String name, Integer hours, Double valuePerHour, Double additionalCharge) {
		super(name, hours, valuePerHour);
		// TODO Auto-generated constructor stub
		this.additionalCharge = additionalCharge;
	}
	
	public Double getAdditionalCharge() {
		return additionalCharge;
	}

	public void setAdditionalCharge(Double additionalCharge) {
		this.additionalCharge = additionalCharge;
	}

	@Override
	protected double payment() {
		//return (this.getHours() * this.getValuePerHour()) + ( this.additionalCharge * 1.1);
		return super.payment() + ( this.additionalCharge * 1.1);
	}
}

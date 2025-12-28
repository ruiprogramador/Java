package defaults_methods.services;

import java.security.InvalidParameterException;

public class BrazilInterestService implements InterestService {
	private Double interestRate;

	public BrazilInterestService(Double interestRate) {
		//super();
		this.interestRate = interestRate;
	}
	
	@Override
	public Double getInterestRate() {
		return interestRate;
	}

	public void setInterestRate(Double interestRate) {
		this.interestRate = interestRate;
	}
	
	@Override
	/*public double payment(double amount, int months) {
		if(months < 0) {
			throw new InvalidParameterException("Months must be greater than 0!");
		}
		return amount * Math.pow((1.0 + this.getInterestRate() / 100), months);
	}*/
}

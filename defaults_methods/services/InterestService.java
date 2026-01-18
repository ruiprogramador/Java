package defaults_methods.services;

import java.security.InvalidParameterException;

public interface InterestService {
	Double getInterestRate();
	// double payment(double amount, int months);
	default double payment(double amount, int months) {
		if(months < 0) {
			throw new InvalidParameterException("Months must be greater than 0!");
		}
		return amount * Math.pow((1.0 + this.getInterestRate() / 100), months);
	}
}

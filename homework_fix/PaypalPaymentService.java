package homework_fix;

public class PaypalPaymentService implements OnlinePaymentService {

	@Override
	public double PaymentFee(double amount) {
		return 0.02 * amount;
	}

	@Override
	public double interest(double amount, int month) {
		return (0.01 * amount * month);
	}
	
}

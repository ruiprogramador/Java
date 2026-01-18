package homework_fix;

public interface OnlinePaymentService {
	double PaymentFee(double amount);
	double interest(double amount, int months);
}

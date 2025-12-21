package homework.services;

public class PaypalService implements GeneralService{
	/*public double jurosSimples(int nrParcela, double payment) {
		return payment + ((1 / 100) * nrParcela);
	}*/
	public double totalPayment(int nrParcela, double payment) {
		double jurosSimples = payment + ((0.01 * payment) * nrParcela);
		double paymentPay = (0.02 * jurosSimples) + jurosSimples;
		return paymentPay;
	}
}

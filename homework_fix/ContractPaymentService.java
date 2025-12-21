package homework_fix;

import java.time.LocalDate;

public class ContractPaymentService {
	private OnlinePaymentService onlinePaymentService;

	public ContractPaymentService(OnlinePaymentService onlinePaymentService) {
		this.onlinePaymentService = onlinePaymentService;
	}
	
 	public void processContract(ContractFixed contract, int months) {
 		
 		double basicQuota = contract.getTotalValue() / months;
 		
 		for(int i = 1; i <= months; i++) {
 			LocalDate dueDate = contract.getDate().plusMonths(i);
 			
 			double interest = onlinePaymentService.interest(basicQuota, i);
 			
 			double fee = onlinePaymentService.PaymentFee(interest);
 			
 			double quota = basicQuota + interest + fee;
 			
 			contract.getInstallments().add(new Installment(dueDate, quota));
 		}
 		
 	}
}

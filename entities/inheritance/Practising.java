package entities.inheritance;

import java.util.Locale;

public class Practising {

	public static void main(String[] args) throws Exception {
		Locale.setDefault(Locale.US);
		Account acc = new Account(1001, "Maria", 3000.0);
		BusinessAccount bcc = new BusinessAccount(1002, "José", 1000.0, 500.0);
		
		// Upcasting
		Account acc1 = bcc; // Uma business acount é uma account
		Account acc2 = new BusinessAccount(1003, "Rita", 2000.0, 200.0);
		Account acc3 = new SavingsAccount(1005, "Luis", 3300.0, 0.01);
		
		// Downcasting
		// BusinessAccount acc4 = acc2; - Error
		BusinessAccount acc4 = (BusinessAccount)acc2; acc4.loan(100.0);
		// BusinessAccount acc5 = (BusinessAccount)acc3; - Isto não pode acontecer porque o acc3 é uma instancia de SavingsAccount
		if(acc3 instanceof BusinessAccount) {
			BusinessAccount acc5 = (BusinessAccount)acc3;
			acc5.loan(200.0);
			System.out.println("Loan!");
		}
		if(acc3 instanceof SavingsAccount) {
			SavingsAccount acc5 = (SavingsAccount)acc3;
			acc5.updateBalance();
			System.out.println("Update!");
		}
		
		acc.withdraw(200.0);
		System.out.println(acc.getBalance());
		
		acc2.withdraw(200.0);
		System.out.println(acc2.getBalance());
		
		acc3.withdraw(200.0);
		System.out.println(acc3.getBalance());
	}

}

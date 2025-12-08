package abstract_classes;

import entities.inheritance.Account;

public class BusinessAccount extends Account {
	private Double loanLimit;
	
	public BusinessAccount(Integer number, String holder, Double balance, Double loanLimit) {
		super(number, holder, balance);
		this.loanLimit = loanLimit;
		// TODO Auto-generated constructor stub
	}

	public Double getLoanLimit() {
		return loanLimit;
	}

	public void setLoanLimit(Double loanLimit) {
		this.loanLimit = loanLimit;
	}
	
	public void loan(double amount) throws Exception {
		if(amount > this.loanLimit) {
			throw new Exception("Não pode efetuar isto!");
		}else {
			deposit(amount);
		}
	}
	
	@Override
	public void withdraw(double amount) {
		// para além de herdarmos o método, vamos fazer um novo desconto.
		super.withdraw(amount);
		balance -= 2.0;
	}
}

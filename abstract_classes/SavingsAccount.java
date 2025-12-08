package abstract_classes;

import entities.inheritance.Account;

public final class SavingsAccount extends Account{
	
	private Double interestRate;

	public SavingsAccount(Integer number, String holder, Double balance, Double interestRate) {
		super(number, holder, balance);
		this.interestRate = interestRate;
	}

	public Double getInterestRate() {
		return interestRate;
	}

	public void setInterestRate(Double interestRate) {
		this.interestRate = interestRate;
	}
	
	@Override
	public final void withdraw(double amount) {
		this.balance -= amount;
	}
	
	/**
	 * Atualizar o saldo com base nas taxas de juro
	 */
	public void updateBalance() {
		balance += balance * this.interestRate;
	}
	
}

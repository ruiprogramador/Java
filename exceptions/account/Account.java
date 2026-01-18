package exceptions.account;

import model.exceptions.DomainException;

public class Account {
	private Integer number;
	private String holder;
	private Double balance;
	private Double withdrawLimit;
	
	public Account(Integer number, String holder, Double balance, Double withdrawLimit) {
		// super();
		this.number = number;
		this.holder = holder;
		this.balance = balance;
		this.withdrawLimit = withdrawLimit;
	}

	public Integer getNumber() {
		return number;
	}

	/*public void setNumber(Integer number) {
		this.number = number;
	}*/

	public String getHolder() {
		return holder;
	}

	/*public void setHolder(String holder) {
		this.holder = holder;
	}*/

	public Double getBalance() {
		return this.balance;
	}

	/*public void setBalance(Double balance) {
		this.balance = balance;
	}*/

	public Double getWithdrawLimit() {
		return withdrawLimit;
	}

	/*public void setWithdrawLimit(Double withdrawLimit) {
		this.withdrawLimit = withdrawLimit;
	}*/
	public void deposit(Double amount) {
		this.balance += amount;
	}
	public void withdraw(Double amount) throws DomainException {
		if(amount > this.getBalance() || amount > this.getWithdrawLimit()) {
			// throw new DomainException("Operação não pode ser efetuada!");
			if(amount > this.getBalance()) {
				throw new DomainException("Not enough balance!");
			}
			if(amount > this.getWithdrawLimit()) {
				throw new DomainException("The amount exceeds withdraw limit!");
			}
		}else {
			this.balance = this.balance - amount;
		}
	}

	@Override
	public String toString() {
		return "New Balance : " + String.format("%.2f", this.getBalance());
	}
}

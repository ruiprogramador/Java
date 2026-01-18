package entities.inheritance;

// public class SavingsAccount extends Account{

// Para evitar que sejam criadas subclasses de SavingsAccount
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
	public final void withdraw(double amount) { // difere do withdraw do account e deixa de ser possível sobrepor o withdraw de savingsAccount
		this.balance -= amount;
	}
	
	/**
	 * Atualizar o saldo com base nas taxas de juro
	 */
	public void updateBalance() {
		balance += balance * this.interestRate;
	}
	
}

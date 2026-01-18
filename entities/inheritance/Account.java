package entities.inheritance;

public class Account {
	private Integer number;
	private String holder;
	//private Double balance;
	protected Double balance;
	
	public Account(Integer number, String holder, Double balance) {
		super();
		this.number = number;
		this.holder = holder;
		this.balance = balance;
	}

	public Integer getNumber() {
		return number;
	}

	public void setNumber(Integer number) {
		this.number = number;
	}

	public String getHolder() {
		return holder;
	}

	public void setHolder(String holder) {
		this.holder = holder;
	}

	public Double getBalance() {
		return balance;
	}

	public void setBalance(Double balance) {
		this.balance = balance;
	}
	
	/*public void withdraw(double amount) {
		this.balance -= amount;
	}*/
	public void withdraw(double amount) {
		this.balance = this.balance - amount - 5.0;
	}
	
	public void deposit(double amount) {
		this.balance += amount;
	}
}

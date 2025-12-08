package entities;

public class ExercBankAccount {
	private int acc_nr;
	private String acc_holder;
	private double deposit;
	
	public ExercBankAccount() {}
	
	public ExercBankAccount(
			int acc_nr
			, String acc_holder
			, /*double deposit*/ double initialDeposit
	) {
		this.acc_nr = acc_nr;
		this.acc_holder = acc_holder;
		this.setDeposit(initialDeposit);
		//this.deposit = deposit;
	}
	
	public ExercBankAccount(int acc_nr, String acc_holder) {
		this.acc_nr = acc_nr;
		this.acc_holder = acc_holder;
		this.deposit = 0;
	}
	
	public int getAcc_nr() {
		return acc_nr;
	}
	/*public void setAcc_nr(int acc_nr) {
		this.acc_nr = acc_nr;
	}*/
	public String getAcc_holder() {
		return acc_holder;
	}
	public void setAcc_holder(String acc_holder) {
		this.acc_holder = acc_holder;
	}
	public double getDeposit() {
		return deposit;
	}
	public void setDeposit(double deposit) {
		this.deposit = deposit;
	}
	
	public void addDeposit(double deposit) {
		this.deposit += deposit;
	}
	
	public void removeDeposit(double deposit) {
		this.deposit = this.deposit - deposit - 5;
	}
	
	public String toString(boolean update_acc) {
		String info = "";
		
		info += (update_acc == true) ? "Updated account data:\n" : "Account data:\n";
		
		info += "Account " + this.getAcc_nr() 
		+ ", Holder: " + this.getAcc_holder() 
		+ ", Balance: $ " + String.format("%.2f", this.getDeposit());
		
		return info;
	}
	
	
	
	
}

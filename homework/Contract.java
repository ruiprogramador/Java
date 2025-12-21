package homework;

import java.time.LocalDate;

public class Contract {
	private Integer contractNr;
	private LocalDate contractDate;
	private double contractTotal;
	
	private Parcelas parcelas;
	
	public Contract(Integer contractNr, LocalDate contractDate, double contractTotal) {
		super();
		this.contractNr = contractNr;
		this.contractDate = contractDate;
		this.contractTotal = contractTotal;
	}

	public Integer getContractNr() {
		return contractNr;
	}

	public void setContractNr(Integer contractNr) {
		this.contractNr = contractNr;
	}

	public LocalDate getContractDate() {
		return contractDate;
	}

	public void setContractDate(LocalDate contractDate) {
		this.contractDate = contractDate;
	}

	public double getContractTotal() {
		return contractTotal;
	}

	public void setContractTotal(double contractTotal) {
		this.contractTotal = contractTotal;
	}

	public Parcelas getParcelas() {
	    return parcelas;
	}
	
	public void setParcelas(Parcelas parcelas) {
	    this.parcelas = parcelas;
	}
	
	public double getBasicPayment() {
		return this.getContractTotal() / this.parcelas.getTotalParcelas();
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		for(int i = 1; i <= this.parcelas.getTotalParcelas(); i++) {
			sb.append(this.getContractDate().plusMonths(i));
			sb.append(" - ");
			sb.append(this.parcelas.totalPayment(i));
			sb.append("\n");
		}
		return sb.toString();
	}
	
}

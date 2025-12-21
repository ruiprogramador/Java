package homework;

import homework.services.GeneralService;

public class Parcelas {
	private int totalParcelas;
	private Contract contract;
	
	private GeneralService service;

	public Parcelas(int totalParcelas, Contract contract, GeneralService service) {
		super();
		this.totalParcelas = totalParcelas;
		this.contract = contract;
		this.service = service;
	}

	public int getTotalParcelas() {
		return totalParcelas;
	}

	public void setTotalParcelas(int totalParcelas) {
		this.totalParcelas = totalParcelas;
	}
	
	public double totalPayment(int nrParcela) {
		return this.service.totalPayment(nrParcela, this.contract.getBasicPayment());
	}
}

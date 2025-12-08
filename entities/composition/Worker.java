package entities.composition;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

public class Worker {
	private String name;
	private WorkerLevel level;
	private double baseSalary;
	private Department department;
	private List<HourContract> contracts = new ArrayList<HourContract>();

	public Worker(String name, WorkerLevel level, double baseSalary, Department dept) {
		this.name = name;
		this.level = level;
		this.baseSalary = baseSalary;
		//this.department = dept.getName();
		this.department = dept;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public WorkerLevel getLevel() {
		return level;
	}

	public void setLevel(WorkerLevel level) {
		this.level = level;
	}

	public double getBaseSalary() {
		return baseSalary;
	}

	public void setBaseSalary(double baseSalary) {
		this.baseSalary = baseSalary;
	}

	public String getDepartment() {
		return this.department.getName();
	}

	public void setDepartment(Department department) {
		this.department = department;
	}

	public List<HourContract> getContracts() {
		return this.contracts;
	}

	/*public void setContracts(List<HourContract> contracts) {
		this.contracts = contracts;
	}*/

	public void addContract(HourContract contract) {
		this.contracts.add(contract);
	}
	
	public void removeContract(HourContract contract) {
		this.contracts.remove(contract);
	}
	
	/*@SuppressWarnings("deprecation")
	private double income(int year, int month) {
		//double incom = 0;
		//incom += contracts.forEach(HourContract t -> (t.getDate().getMonth() == month && t.getDate().getYear() == year) ? t.totalValue() : 0 );
		//return incom;
		double incom = 0;
		for(HourContract t: contracts) {
			if(t.getDate().getMonth() == month && t.getDate().getYear() == year) {
				incom += t.totalValue();
			}
		}
		return incom + this.baseSalary;
	}*/
	public double income(int year, int month) {
		Calendar cal = Calendar.getInstance();
		return this.baseSalary 
				+ contracts.stream()
				.filter(t -> cal.get(Calendar.MONTH) == month && cal.get(Calendar.YEAR) == year)
				.mapToDouble(HourContract::totalValue)
				.sum();
	}

	@Override
	public String toString(int month, int year) {
		return "Name: " + this.name 
			+ "\n" + "Department: " + this.department.getName()
			+ "\n" + "Income for " + String.format("%.2f", this.income(year, month))
		;
	}
}

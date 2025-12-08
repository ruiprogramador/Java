package entities;

public class ExercEmployee {
	public String name = "";
	public double grossSalary = 0;
	public double tax = 0;
	
	public double netSalary() {
		return this.grossSalary - tax;
	}
	
	public void increaseSalary(double percentage) {
		this.grossSalary = (this.grossSalary * (percentage / 100)) + this.grossSalary;
		System.out.printf("Updated data: %s, $ %.2f\n", this.name, this.netSalary());
	}
	
	public String toString() {
		return 
				"Employee:" + this.name + ", $ " + String.format("%.2f", this.netSalary())
		;
	}
}

package entities;

public class ExercEmployeeList {
	private Integer id;
	private String name;
	private Double salary;
	private Double percentage;
	
	public ExercEmployeeList(Integer id, String name, Double salary) {
		this.id = id;
		this.name = name;
		this.salary = salary;
		this.percentage = 0.00;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getName() {
		return this.name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public Double getSalary() {
		return this.salary;
	}

	public void setSalary(Double salary) {
		this.salary = salary;
	}
	
	public void increaseSalary(double percentage) {
		this.salary = this.salary + (this.salary * (percentage / 100));
	}
	
	@Override
	public String toString() {
		return this.id + ", " + this.getName() + ", " + String.format("%.2f", this.getSalary());
	}
}

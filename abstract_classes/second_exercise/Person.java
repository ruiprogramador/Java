package abstract_classes.second_exercise;

public abstract class Person {
	private String name;
	private Double rent;
	public Person(String name, Double rent) {
		//super();
		this.name = name;
		this.rent = rent;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public Double getRent() {
		return rent;
	}
	public void setRent(Double rent) {
		this.rent = rent;
	}
	
	public abstract double taxes();
	
	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append(this.name); sb.append(" $ "); sb.append("{0}");
		return sb.toString();
	}
}

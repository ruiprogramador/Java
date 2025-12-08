package abstract_classes.second_exercise;

public class Company extends Person {
	private int nr_func;

	public Company(String name, Double rent, int nr_func) {
		super(name, rent);
		this.nr_func = nr_func;
	}

	public int getNr_func() {
		return nr_func;
	}

	public void setNr_func(int nr_func) {
		this.nr_func = nr_func;
	}
	
	public double getNormalTaxes() {
		if(this.getNr_func() > 10) {
			return this.getRent() * 0.14;
		}else {
			return this.getRent() * 0.16;
		}
	}
	
	@Override
	public double taxes() {
		return this.getNormalTaxes();
	}
	
	@Override
	public String toString() {
		String pai = super.toString();
		String filho = pai.replace("{0}", String.format("%.2f", this.taxes()));
		return filho;
	}
}

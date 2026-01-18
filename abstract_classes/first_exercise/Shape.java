package abstract_classes.first_exercise;

// Como temos um método abstrato, é obrigatõrio usar abstract na classe.
public abstract class Shape {
	private Color color;
	
	public Shape(Color color) {
		// super();
		this.color = color;
	}

	public Color getColor() {
		return color;
	}

	public void setColor(Color color) {
		this.color = color;
	}

	public abstract double area(); // método abstrato
}

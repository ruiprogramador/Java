package abstract_classes.first_exercise;

//Como a classe Circulo não é abstrata, ela é obrigada a sobreescrever o método abstrato da superclasse.
public class Circle extends Shape{
	private Double radius;

	public Circle(Color color, Double radius) {
		super(color);
		this.radius = radius;
	}

	public Double getRadius() {
		return radius;
	}

	public void setRadius(Double radius) {
		this.radius = radius;
	}

	// A classe Circulo extende a classe Shape e tem que implementar obrigatoriamente o método abstrato area
	@Override
	public double area() {
		return Math.PI * Math.pow(this.radius, 2);
	}
	
}

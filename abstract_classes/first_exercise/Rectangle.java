package abstract_classes.first_exercise;

// Como a classe retangulo não é abstrata, ela é obrigada a sobreescrever o método abstrato da superclasse.
public class Rectangle extends Shape {
	private Double width;
	private Double height;
	public Rectangle(Color color, Double width, Double height) {
		super(color);
		this.width = width;
		this.height = height;
	}
	
	// A classe retangulo extende a classe Shape e tem que implementar obrigatoriamente o método abstrato area
	@Override
	public double area() {
		return this.width * this.height;
	}
	
}

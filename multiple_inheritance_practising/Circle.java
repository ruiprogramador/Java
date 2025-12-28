package multiple_inheritance_practising;

public class Circle extends AbstractShape {
	
	private Double radius;

	public Circle(Color color, Double radius) {
		super(color);
		// TODO Auto-generated constructor stub
		this.radius = radius;
	}

	public Double getRadius() {
		return radius;
	}

	public void setRadius(Double radius) {
		this.radius = radius;
	}

	@Override
	public double area() {
		// TODO Auto-generated method stub
		return Math.PI * Math.pow(this.getRadius(), 2);
	}

}

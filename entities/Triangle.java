package entities;

public class Triangle {
	public double a;
	public double b;
	public double c;
	
	public double area() {
		double p = (this.a + this.b + this.c) / 2.0;
		return Math.sqrt(p * (p- this.a) * (p - this.b) * (p - this.c));
	}
	
	public void imprimirArea(String nome_triangulo) {
		System.out.printf(
				"Área do Triangulo %c : %.4f%n"
				, nome_triangulo.charAt(0)
				, this.area()
		);
	}
}

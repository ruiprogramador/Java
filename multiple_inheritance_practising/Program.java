package multiple_inheritance_practising;

import java.util.Locale;

public class Program {

	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		// TODO Auto-generated method stub
		AbstractShape s1 = new Circle(Color.BLUE, 2.0);
		Shape s2 = new Rectangle(Color.YELLOW, 2.0, 3.0);
		
		System.out.println(" ******** Circle Area ********");
		System.out.println(s1.area());
		System.out.println(" ******** Circle Color ********");
		System.out.println(s1.getColor());
		System.out.println(" ******** Rectangle Area ********");
		System.out.println(s2.area());
	}

}

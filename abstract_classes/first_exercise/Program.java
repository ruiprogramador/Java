package abstract_classes.first_exercise;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class Program {

	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the number of shapes:");
		int nr_shapes = sc.nextInt(); sc.nextLine();
		List <Shape> list_shapes = new ArrayList<Shape>();
		for(int i = 0; i < nr_shapes; i++)
		{
			System.out.println("Shape #" + (i + 1) + " data:");
			System.out.print("Rectangle or Circle (r/c)?");
			char shape_format = sc.nextLine().charAt(0);
			boolean shape_valid = shape_format == 'c' || shape_format == 'r' ? true : false;
			while(shape_valid == false)
			{
				System.out.println("Shape #" + (i + 1) + " data:");
				System.out.println("Rectangle or Circle (r/c)?");
				shape_format = sc.nextLine().charAt(0);
				shape_valid = shape_format == 'c' || shape_format == 'r' ? true : false;
			}
			
			System.out.print("Color (BLACK/BLUE/RED):");
			String color = sc.nextLine();
			boolean valid_color = false;
			for(Color c: Color.values()) {
				valid_color = c.toString().equals(color);
				
				if(valid_color == true) {break;}
				
			}
			while(valid_color == false)
			{
				System.out.print("Color (BLACK/BLUE/RED):");
				color = sc.nextLine();
				for(Color c: Color.values()) {
					valid_color = c.toString().equals(color);
					
					if(valid_color == true) {break;}
				}
			}
			
			switch(shape_format) {
				case 'r':
					System.out.print("Width:");
					double width = sc.nextDouble(); sc.nextLine();
					System.out.print("Height:");
					double height = sc.nextDouble(); sc.nextLine();
					list_shapes.add(new Rectangle(Color.valueOf(color), width, height ));
				break;
				case 'c': 
					System.out.print("Radius:");
					double radius = sc.nextDouble(); sc.nextLine();
					list_shapes.add(new Circle(Color.valueOf(color),radius));
				break;
			}
		}
		
		System.out.println("SHAPE AREAS:");
		for(int i = 0; i < list_shapes.size(); i++)
		{
			System.out.println(list_shapes.get(i).area());
		}
	}

}

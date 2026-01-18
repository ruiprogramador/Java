import java.util.Locale;
import java.util.Scanner;

import entities.ProductLesson;
import entities.Triangle;

public class orientacao_objetos {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Locale.setDefault(Locale.US);
		/*Triangle tri1 = new Triangle(), tri2 = new Triangle();
		Scanner sc = new Scanner(System.in);
		System.out.println("Medidas do Triangulo 1 : ");
		tri1.a = sc.nextDouble();
		tri1.b = sc.nextDouble();
		tri1.c = sc.nextDouble();
		
		System.out.println("Medidas do Triangulo 2 : ");
		tri2.a = sc.nextDouble();
		tri2.b = sc.nextDouble();
		tri2.c = sc.nextDouble();
		
		double areaTri1 = tri1.area();
		double areaTri2 = tri2.area();
		
		tri1.imprimirArea("1");
		tri2.imprimirArea("2");*/
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter product data : ");
		System.out.println("Product Name : ");
		String name = sc.nextLine();
		System.out.println("Product Price : ");
		double price = sc.nextDouble();
		// System.out.println("Product Quantity : ");
		// int qty = sc.nextInt();
		// ProductLesson product = new ProductLesson(name, price, qty);
		// ProductLesson product = new ProductLesson(name, price);
		
		ProductLesson product = new ProductLesson();
		System.out.println("Product Quantity : ");
		int qty = sc.nextInt();
		product.setName(name);
		product.setQuantity(qty);
		product.setPrice(price);
		System.out.println("Product Name : " + product.getName());
		System.out.println("Product Price : " + product.getPrice());
		System.out.println("Product Qty : " + product.getQuantity());
	}

}

package entities.inheritance.second_exercise;
import entities.inheritance.second_exercise.Product;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

import entities.exercises.orders.Product;

public class Program {

	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the nr of products:");
		int nr_products = sc.nextInt();  sc.nextLine();
		List <Product> list_products = new ArrayList<Product>();
		DateTimeFormatter dtf = DateTimeFormatter.ofPattern("YYYY.MM.DD");
		for(int i = 0; i < nr_products; i++) {
			System.out.println("Common, used or imported (c/u/i)?");
			char answer = sc.nextLine().charAt(0);
			System.out.println("Name:");
			String name = sc.nextLine();
			System.out.println("Price:");
			double price = sc.nextDouble(); sc.nextLine();
			switch (answer) {
				case 'c':
					Product product = new Product(name, price);
					list_products.add(product);
					break;
				case 'u':
					System.out.println("Manufacture Date (YYYY.MM.DD):");
					String manuf_date = sc.nextLine();
					list_products.add(new UsedProduct(name, price, LocalDateTime.parse(manuf_date, dtf)));
					break;
				case 'i':
					System.out.println("Customs fee:");
					double customs_fee = sc.nextDouble(); sc.nextLine();
					list_products.add(new ImportedProduct(name, price, customs_fee));
					break;
				default:
					throw new IllegalArgumentException("Unexpected value: " + answer);
			}
			// fiquei aqui
		}
	}

}

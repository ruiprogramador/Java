package entities.exercises.orders;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Locale;
import java.util.Scanner;

public class ClientDataExercise {

	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter client data:");
		System.out.print("Name:");
		String name = sc.nextLine();
		System.out.print("Email:");
		String email = sc.nextLine();
		System.out.print("Birth Date (YYYY.MM.DD):");
		String birthDate = sc.nextLine();
		boolean valid_date = false;
		DateTimeFormatter dtf01 = DateTimeFormatter.ofPattern("yyyy.MM.dd");
		LocalDate birthDateValid = null;
		while (true) {
		    try {
		        birthDateValid = LocalDate.parse(birthDate, dtf01);
		        break;  // valid date → exit loop
		    } catch (DateTimeParseException e) {
		        System.out.println("Invalid date format. Please try again.");
		        System.out.print("Birth Date (yyyy.MM.dd): ");
		        birthDate = sc.nextLine();
		    }
		}
		Client c = new Client(name, email, birthDateValid);
		
		System.out.println("Enter order data:");
		System.out.print("Status:");
		String orderStatus = sc.nextLine().toUpperCase();
		boolean orderStatusValid = false;
		// orderStatusValid = OrderStatus.values().equals(orderStatus);
		for(OrderStatus stat : OrderStatus.values())
		{
			if(stat.name().equals(orderStatus)) {
				orderStatusValid = true;
				break;
			}
		}
		while(orderStatusValid == false) {
			System.out.print("Status:");
			orderStatus = sc.nextLine().toUpperCase();
			
			for(OrderStatus stat : OrderStatus.values())
			{
				System.out.println("Stat Name :"  + stat.name());
				System.out.println("Order Introduced :"  + orderStatus);
				if(stat.name().equals(orderStatus)) {
					orderStatusValid = true;
					break;
				}
			}
		}
		System.out.print("How many items to this order?");
		int nr_items = sc.nextInt(); sc.nextLine();
		Order ord = new Order(OrderStatus.valueOf(orderStatus), c);
		
		for(int i = 0; i < nr_items; i++) {
			System.out.println("Enter #" + (i+1) + " item data:");
			System.out.print("Product name:");
			String product_name = sc.nextLine();
			System.out.print("Product price:");
			double product_price = sc.nextDouble(); sc.nextLine();
			System.out.print("Product quantity:");
			int quantity = sc.nextInt(); sc.nextLine();
			
			Product p = new Product(product_name, product_price);
			
			ord.addItem(new OrderItem(quantity, p));
		}
		System.out.println("Order Summary:");
		System.out.println(ord.toString());
	}

}

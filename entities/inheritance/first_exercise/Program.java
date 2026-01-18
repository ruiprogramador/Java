package entities.inheritance.first_exercise;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class Program {

	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the number of employees:");
		int nr_emp = sc.nextInt(); sc.nextLine();
		List<Employee>employees = new ArrayList<Employee>();
		for(int i = 0; i < nr_emp; i++) {
			System.out.println("Employee #" + (i+1) + " data:");
			System.out.print("Outsourced (y/n)?");
			char answer = sc.nextLine().charAt(0);
			System.out.print("Name:");
			String name = sc.nextLine();
			System.out.print("Hours:");
			int hours = sc.nextInt(); sc.nextLine();
			System.out.print("Value per hour:");
			double value_hour = sc.nextDouble(); sc.nextLine();
			
			switch (answer) {
				case 'y': 
					System.out.print("Additional charge:");
					double additionalCharge = sc.nextDouble(); sc.nextLine();
					employees.add(new OutsourceEmployee(name, hours, value_hour, additionalCharge));
					break;
				default:
					employees.add(new Employee(name, hours, value_hour));
					break;
			}
		}
		System.out.println("PAYMENTS:");
		for(int i = 0; i < employees.size(); i++) {
			System.out.println(employees.get(i).toString());
		}
	}

}

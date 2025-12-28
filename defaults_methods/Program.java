package defaults_methods;

import java.util.Locale;
import java.util.Scanner;

import defaults_methods.services.BrazilInterestService;

public class Program {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Amount:");
		double amount = sc.nextDouble();
		
		System.out.println("Months:");
		int months = sc.nextInt();
		
		BrazilInterestService bis = new BrazilInterestService(2.0);
		double payment = bis.payment(amount, months);
		
		System.out.println("****** Payment after " + months + " months:");
		System.out.println(String.format("%.2f", payment));
		
		sc.close();
	
	}

}

package entities;

import java.util.Locale;
import java.util.Scanner;

import entities.ExercBankAccount;

public class third_exerc_poo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Locale.setDefault(Locale.US);
		ExercBankAccount exerc;
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter account number : ");
		int number = sc.nextInt();
		sc.nextLine();
		System.out.println("Enter account holder : ");
		String name = sc.nextLine();
		System.out.println("Is there an initial deposit? (y/n)");
		String answer = sc.next();
		double deposit = 0;
		switch (answer.charAt(0)) {
			case 'y': 
				System.out.println("Enter initial deposit value : ");
				deposit = sc.nextDouble();
				sc.nextLine();
				break;
			case 'n':
				break;
			default:
				throw new IllegalArgumentException("Unexpected value: " + answer);
		}
		/*ExercBankAccount exerc*/ exerc = new ExercBankAccount(number, name, deposit);
		System.out.println(exerc.toString(false));
		
		System.out.println("Enter a deposit value:");
		deposit = sc.nextDouble();
		sc.nextLine();
		
		exerc.addDeposit(deposit);
		System.out.println(exerc.toString(true));
		
		System.out.println("Enter a withdraw value:");
		deposit = sc.nextDouble();
		sc.nextLine();
		
		exerc.removeDeposit(deposit);
		System.out.println(exerc.toString(true));
		
	}

}

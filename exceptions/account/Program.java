package exceptions.account;

import java.util.InputMismatchException;
import java.util.Locale;
import java.util.Scanner;

import model.exceptions.DomainException;

public class Program {

	public static void main(String[] args) {
		/*
		 	Fazer um programa para ler os dados de uma conta bancária e depois realizar um saque na 
		 	conta bancária, mostrando o novo saldo. 
		 	Um saque não pode ocorrer se :
		 	-> Se não houver saldo na conta
		 	-> Se o valor do saque for superior ao limite de saque na conta
		 	Implementar a conta bancária conforme abaixo :
		 		Account
		 			number 			: Integer
		 			holder 			: String
		 			balance			: Double
		 			withdrawLimit	: Double
		 			
		 		deposit(amount: Double) 	: void
		 		withdraw(amount: Double) 	: void
		*/
		Scanner sc = new Scanner(System.in);
		Locale.setDefault(Locale.US);
		try {
			System.out.println("Enter Account Data:");
			System.out.print("Number : ");
			int acc_nr = sc.nextInt(); sc.nextLine();
			System.out.print("Holder : ");
			String holder_acc = sc.nextLine();
			System.out.print("Initial Balance : ");
			Double balance_acc = sc.nextDouble(); sc.nextLine();
			System.out.print("Withdraw Limit : ");
			Double withdraw_limit = sc.nextDouble(); sc.nextLine();
			
			Account account = new Account(acc_nr, holder_acc, balance_acc, withdraw_limit);
			
			System.out.print("Enter amount for withdraw : ");
			double withdraw_amt = sc.nextDouble(); sc.nextLine();
			account.withdraw(withdraw_amt);
			System.out.println(account.toString());
		}catch(IndexOutOfBoundsException ex) {
			System.out.println("Index não encontrado!");
		}catch(InputMismatchException ex) {
			System.out.println("Digites valores de entrada corretos!");
		}catch(DomainException ex) {
			// System.out.println(ex.getMessage());
			 System.out.println(ex.getMsg());
		}
		
	}

}

package abstract_classes.second_exercise;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class Program {

	public static void main(String[] args) throws Exception {
		Scanner sc = new Scanner(System.in);
		Locale.setDefault(Locale.US);
		/*
			Faça um programa para ler os dados de N Contribuintes (N Fornecido pelo utilizador), os quais podem ser pessoa 
			física ou pessoa jurídica, e depois mostrar o valor do imposto pago por cada um, bem como o total de imposto
			arrecadado.
			
			Dados de Pessoa Física 		: Nome, Renda Anual, Gastos c/ Saúde.
			Dados de Pessoa Jurídica 	: Nome, Renda Anual, Número de Funcionários
			
			As regras para cálculo de imposto são as seguintes : 
			
			Pessoa Física 	:
			 	- Renda < 20000.00 	-> 	15% Imposto
			 			> 20000.00 	-> 	25% Imposto
			 	- Gastos c/ Saúde	->	50% dos Gastos são abatidos nos impostos
			 	
			 	Exemplo : Renda 50000, Gastos c/ Saúde 2000
			 			(50000 * 25%) - (2000 * 50%) = 11500.00 (Total Imposto)
			 			
			Pessoa Jurídica :
			
				- Empresa > 10 Funcionários 	-> 14% Imposto
				- Empresa <= 10 Funcionários	-> 16% Imposto
		*/
		System.out.print("Enter the number of taxpayers:");
		int nr_taxprayers = sc.nextInt(); sc.nextLine();
		List <Person> list_persons = new ArrayList<Person>();
		for(int i = 0; i < nr_taxprayers; i++) {
			System.out.println("Tax payer #" + (i+1) + " data:");
			System.out.print("Individual or Company:");
			char ic = sc.nextLine().trim().toLowerCase().charAt(0);
			System.out.print("Name:");
			String name = sc.nextLine();
			System.out.print("Anual income:");
			double income = sc.nextDouble(); sc.nextLine();
			switch(ic) {
				case 'i':
					System.out.print("Health expenditures:");
					double health_expenditures = sc.nextDouble(); sc.nextLine();
					list_persons.add(new Physical(name, income, health_expenditures));
					break;
				case 'c':
					System.out.print("Number of employees:");
					int nr_funcs = sc.nextInt(); sc.nextLine();
					list_persons.add(new Company(name, income, nr_funcs));
					break;
				default:
					throw new Exception("Error On Choosen Individual or Company");
			}
		}
		
		System.out.println("TAXES PAID:");
		for(int i = 0; i < nr_taxprayers; i++) {
			System.out.println(list_persons.get(i).toString());
		}
		System.out.println("TOTAL TAXES : $ " + String.format("%.2f", list_persons.stream().mapToDouble(p -> p.taxes()).sum()));
	}

}

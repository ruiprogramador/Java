package entities.composition;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.Scanner;

public class CompositionExercises {

	public static void main(String[] args) throws ParseException {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
		sdf.setLenient(false);
		/*
		 	------------------- 1º Exercicio -------------------
		 	Ler os dados de um trabalhador com N contratos (N fornecido pelo utilizador). A seguir, solicitar do user
		 	um mês e mostrar qual foi o salário do funcionário nesse mês.
		*/
		System.out.print("Enter department's name:");
		String department = sc.nextLine();
		Department dept = new Department(department);
		System.out.println("Enter worker data:");
		System.out.print("Name:");
		String name = sc.nextLine();
		System.out.print("Level:");
		String workerLevel = sc.nextLine();
		System.out.print("Base Salary:");
		double baseSalary = sc.nextDouble(); sc.nextLine();
		
		Worker wk = new Worker(name, WorkerLevel.valueOf(workerLevel), baseSalary, dept);
		
		System.out.print("How many contracts to this worker?");
		int contracts = sc.nextInt(); sc.nextLine();
		for(int i = 0; i < contracts; i++) {
			System.out.println("Enter contract #" + (i+1) + " data:");
			System.out.print("Date (DD/MM/YYYY):");
			Date contract_date = null;
			
			while(contract_date == null) {
				System.out.print("Date (DD/MM/YYYY):");
				String input_date = sc.nextLine();
				
				try {
					contract_date = sdf.parse(input_date);
				}catch(Exception ex) {}
			}
			System.out.print("Value per hour:");
			double value = sc.nextDouble(); sc.nextLine();
			System.out.print("Duration (hours):");
			int hours = sc.nextInt(); sc.nextLine();
			
			HourContract contract = new HourContract(contract_date, value, hours);
			wk.addContract(contract);
		}
		System.out.print("Enter month and year to calculate income (MM/YYYY):");
		String month_year = sc.nextLine();
		int month = Integer.parseInt(month_year.split("/")[0]);
		int year = Integer.parseInt(month_year.split("/")[1]);
		System.out.println(wk.toString());		
	}

}

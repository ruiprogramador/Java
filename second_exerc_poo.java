import java.util.Locale;
import java.util.Scanner;

import entities.ExercEmployee;
import entities.ExercRectangle;
import entities.ExercStudentGrades;

public class second_exerc_poo {

	public static void main(String[] args) {
		/*
		 * ---------------- 1º ----------------
		 * Faça um programa para ler os valores de largura e altura de um retângulo. Em 
		 * seguida, mostra no ecrã o valor da área, perímetro e diagonal. 
		 * Use a class Rectangle que tem como atributos width e height e use os métodos
		 * area, perimeter, diagonal.
		 */
			/*
				try
				{
					Locale.setDefault(Locale.US);
					Scanner sc = new Scanner(System.in);
					ExercRectangle rectangle = new ExercRectangle();
					System.out.println("Enter Rectangle width and height:");
					rectangle.width = sc.nextDouble();
					rectangle.height = sc.nextDouble();
					System.out.println(rectangle.toString());
					sc.close();
				}catch(Exception ex) {
					System.out.println("Width and Height must be a number");
				}
			*/
		/*
		 * ---------------- 2º ----------------
		 * Faça um programa para ler os dados de um funcionário (nome, salário bruto e 
		 * imposto). Em seguida, mostrar os dados do funcionário (nome, salário líquido).
		 * Em seguida, aumentar o salário do funcionário com base na percentagem dada (somente
		 * o salário bruto é afetado pela percentagem) e mostrar novamente os dados do 
		 * funcionário.
		 * Use a class Employee que tem como atributos name, grossSalary e tax e use os 
		 * métodos netSalary e increaseSalary.
		 */
			/*try
			{
				Locale.setDefault(Locale.US);
				Scanner sc = new Scanner(System.in);
				ExercEmployee emp = new ExercEmployee();
				System.out.println("Name:");
				emp.name = sc.nextLine();
				System.out.println("Gross salary:");
				emp.grossSalary = sc.nextDouble();
				System.out.println("Tax:");
				emp.tax = sc.nextDouble();
				System.out.println(emp.toString());
				
				System.out.println("Which percentage to increase salary?");
				emp.increaseSalary(sc.nextDouble());
				sc.close();
			}catch(Exception ex) {
				System.out.println("Enter valid data!");
			}*/
		/*
		 * ---------------- 3º ----------------
		 * Faça um programa para ler o nome de um aluno e as três notas que ele obteve nos 
		 * 3 trimestres do ano (1º trimeste vale 30, 2º trimestre e 3º trimestre valem 35 
		 * cada). No final, mostrar qual a nota final anual do aluno. Além disso, deverá 
		 * indicar ao utilizador se o aluno está aprovado (PASS) ou não (FAILED). Em caso 
		 * FAILED, dizer quantos pontos faltavam para o aluno passar sendo que o mínimo para
		 * ser aprovado é 60% da nota final anual. O objetivo é criar uma classe Student.
		 */
			try
			{
				Locale.setDefault(Locale.US);
				Scanner sc = new Scanner(System.in);
				ExercStudentGrades stud = new ExercStudentGrades();
				System.out.println("Alune Name:");
				stud.name = sc.nextLine();
				System.out.println("First Grade:");
				stud.first_grade = sc.nextDouble();
				while(stud.first_grade > stud.max_first_grade)
				{
					System.out.println("First Grade:");
					stud.first_grade = sc.nextDouble();
				}
				System.out.println("Second Grade:");
				stud.second_grade = sc.nextDouble();
				while(stud.second_grade > stud.max_second_grade)
				{
					System.out.println("Second Grade:");
					stud.second_grade = sc.nextDouble();
				}
				System.out.println("Third Grade:");
				stud.third_grade = sc.nextDouble();
				while(stud.third_grade > stud.max_third_grade)
				{
					System.out.println("Third Grade:");
					stud.third_grade = sc.nextDouble();
				}
				System.out.println(stud.toString());
				
				sc.close();
			}catch(Exception ex) {
				System.out.println("Enter valid data!");
			}
		/*
		 * ---------------- 4º ----------------
		 * Faça um programa para ler a cotação do dólar. A seguir, pedir um valor em dólares 
		 * a ser comprado por uma pessoa em reais. 
		 * Informar quantos reais a pessoa vai pagar pelo dólar, considerando ainda que a 
		 * pessoa terá de pagar 6% de IOF sobre o valor em dólar. 
		 * Criar uma classe CurrencyConverter para ser responsável pelos cálculos.
		 */
	}

}

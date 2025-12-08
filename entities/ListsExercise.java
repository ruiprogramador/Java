package entities;

import java.util.*;

public class ListsExercise {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		String name;
		double salary;
		int id;
		System.out.println("How many employees will be registered?");
		int nr_employees = sc.nextInt(); sc.nextLine();
		
		//ArrayList<Integer>[] employees = new ArrayList<Integer>();
		List<ExercEmployeeList> employees = new ArrayList<ExercEmployeeList>();
		
		for(int i = 0; i < nr_employees; i++) {
			System.out.println("Emp #" + (i+1) + ":");
			System.out.print("ID:"); id = sc.nextInt(); sc.nextLine();
			
			while(funcEncontrado(employees, id) != -1) {
				System.out.println("Funcionário já se encontra registado no sistema!");
				System.out.print("ID:"); id = sc.nextInt(); sc.nextLine();
			}
			
			System.out.print("Name:"); name = sc.nextLine();
			System.out.print("Salary:"); salary = sc.nextDouble(); sc.nextLine();
			
			employees.add(new ExercEmployeeList(id, name, salary));
			
			System.out.println();
		}
		
		System.out.println("Enter the employee id that will have salary increase:");
		int nr_func = sc.nextInt();
		
		/*while(funcEncontrado(employees, nr_func) == false) {
			System.out.println("Func not found!");
			System.out.println("Enter the employee id that will have salary increase:");
			nr_func = sc.nextInt();
		}*/
		
		int func_encontrado = funcEncontrado(employees, nr_func);
		
		//if(funcEncontrado(employees, nr_func) == false) {
		if(func_encontrado == -1) {
			System.out.println("This id does not exist!");
		}else {
			System.out.println("Enter the percentage:");
			double percentage = sc.nextDouble();
			
			//employees.get(employees.indexOf(nr_func)).increaseSalary(percentage);
			employees.get(func_encontrado).increaseSalary(percentage);
		}
		
		System.out.println();
		
		System.out.println("List of employees:");
		
		for(int i = 0; i < employees.size(); i++) {
			System.out.println(employees.get(i).toString());
		}
		
		sc.close();
	}
	
	public static int funcEncontrado(List<ExercEmployeeList> func, int nr_func) {
		//return func.forEach(x -> x.getId() == nr_func) ? true : false;
		for(int i = 0; i < func.size(); i++) {
			if(func.get(i).getId() == nr_func) {
				//return true;
				return i;
			}
		}
		return -1;
		//return false;
	}
}

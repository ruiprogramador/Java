package exceptions;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Program {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//method1();

		System.out.println("End of program");
		
		// --------- TENTATIVA DE ABERTURA DE FICHEIROS ---------
		System.out.println(" ********** Início de Leitura de Ficheiros **********");
		leituraFicheiros("C:\\tmp\\in.txt");
		System.out.println(" ********** Fim de Leitura de Ficheiros **********");
	}

	public static void method1() {
		System.out.println(" *********** Start of method1 *********** ");
		method2();
		System.out.println(" *********** End of method1 *********** ");
	}

	public static void method2() {
		System.out.println(" *********** Start of method2 *********** ");
		Scanner sc = new Scanner(System.in);
		try {
			System.out.println("Introduza um nome:");
			String name = sc.nextLine();
			System.out.println("Valor na Posição 5:" + name.split(" ")[5]);
		} catch (ArrayIndexOutOfBoundsException ex) {
			System.out.println("Index INVÁLIDO!!!");
			ex.printStackTrace();
			sc.next();
		} catch (InputMismatchException ex) {
			System.out.println("CARATER INVÁLIDO!");
		}
		sc.close();
		System.out.println(" *********** End of method2 *********** ");
	}
	public static void leituraFicheiros(String folder) {
		File file = new File(folder);
		Scanner sc = null;
		try {
			sc = new Scanner(file);
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			System.out.println("Error opening file : " + e.getMessage());
		}finally{
			if(sc != null) {
				sc.close();
			}
			System.out.println("Block Finally Executed!");
		}
	}
}

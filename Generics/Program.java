package Generics;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

import Generics.services.PrintService;

public class Program {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		/*
		 	1º 	Faça um programa que leia uma quantidade N, depois N números inteiros.
		 		No final, imprima esses valores de forma organizada conforme exemplo.
		 		Em seguinda, informe qual foi o primeiro valor informado.
		*/
		System.out.println("Quantos valores?");
		int total_valores = sc.nextInt(); sc.nextLine();
		//PrintService ps = new PrintService();
		PrintService<String> ps = new PrintService<String>();
		for (Integer i = 0; i < total_valores; i++) {
			/*int value = sc.nextInt(); sc.nextLine();*/
			String value = sc.nextLine();
			ps.addValue(value);
		}
		ps.print();
		System.out.println("Primeiro Valor no Objeto : " + ps.first());
		
		/*
		 	2º 	Uma empresa de consultadoria deseja avaliar a performance de produtos,
		 		funcionários, dentre outras coisas. Um dos cálculos que ela precisa de 
		 		efetuar é encontrar o maior dentre um conjunto de elementos. Faça um 
		 		programa que leia um conjunto de produtos a partir de um arquivo, conforme
		 		exemplo, e depois mostrar o mais caro deles.
		*/
		String path = "C:\\tmp\\products.txt";
		List <Integer> lista_produtos = new ArrayList<Integer>();
		PrintService<Integer> psProducts = new PrintService<Integer>();
		try (BufferedReader br = new BufferedReader(new FileReader(path))) {
			while(br.readLine() != null) {
				lista_produtos.add(Integer.parseInt(br.readLine()));
				br.readLine();
			}
			Integer x = psProducts.max(lista_produtos);
			System.out.println(" ********* MAX ********* ");
			System.out.println(x);
		}catch(Exception ex) {
			ex.printStackTrace();
		}
		
		sc.close();
	}

}

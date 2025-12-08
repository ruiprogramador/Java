import java.util.Locale;
import java.util.Scanner;

import entities.VetorsLessonClasses;

public class vetores {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		/*
			System.out.println("Quantos pesos vai mencionar?");
			int nr_pesos = sc.nextInt();
			double[] vector = new double [nr_pesos];
			double soma_pesos = 0;
			for(int i = 0; i < nr_pesos; i++) {
				System.out.println("Introduza o peso : ");
				vector[i] = sc.nextDouble();
				soma_pesos += vector[i];
			}
			System.out.println
			(
				"Average height : " 
				+ String.format("%.2f", soma_pesos / nr_pesos)
			);
		*/
		System.out.println("Quantos produtos vai referir?");
		int nr_products = sc.nextInt();
		//double[] vector_produtos = new double [nr_products];
		double sum_product_prices = 0;
		VetorsLessonClasses[] product = new VetorsLessonClasses[nr_products];
		for(int i = 0; i < nr_products; i++) {
			System.out.println("Introduza o produto : ");
			String product_name = sc.nextLine();
			System.out.println("Introduza o preço do produto : ");
			double product_price = sc.nextDouble();
			sc.nextLine();
			product[i] = new VetorsLessonClasses(product_name, product_price);
			
			sum_product_prices += product[i].getProduct_price();
		}
		System.out.println(
				"AVERAGE PRICE = " + String.format("%.2f", sum_product_prices / nr_products)
		);
	}
}

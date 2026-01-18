package Generics.delimited_wildcards;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class Program {

	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		List <Shape> shapeList = new ArrayList<>();
		shapeList.add(new Rectangle(3.0, 2.0));
		shapeList.add(new Circle(2.0));
		
		List <Rectangle> rectanglesList = new ArrayList<>();
		rectanglesList.add(new Rectangle (3.0, 4.0));
		rectanglesList.add(new Rectangle (3.7, 4.8));
		
		// System.out.printf("Total Area : %.2f", totalAreas(shapeList));
		System.out.printf("Total Area : %.2f", totalAreas(rectanglesList));
		
		
		/*
		 *
		 *  2º Problema - Covariância
		 * 
		*/
		
		List<Integer> inteiros = new ArrayList <>();
		inteiros.add(10);
		inteiros.add(15);
		List <? extends Number> listaNumeros = inteiros;
		
		Number firstNumber = listaNumeros.get(0);
		System.out.println("\nFirst number: " + firstNumber);
		// listaNumeros.add(70); erro de compilação
		
		/*
		 *
		 *  2º Problema - Contravância
		 * 
		*/
		List<Object> objetos = new ArrayList <>();
		objetos.add("Maria");
		objetos.add("Alex");
		List <? super String> listaStrings = objetos;
		listaStrings.add("Bob");
		listaStrings.add("Ana");
		Object firstObject = listaStrings.get(0);
		System.out.println("First object: " + firstObject);

		List <? super Integer> listaInteiros = objetos;
		listaInteiros.add(100);
		listaInteiros.add(200);
		// Number firstObj = listaInteiros.get(0);
		// System.out.println("First object in listaInteiros: " + firstObj);

		/*
		 *
		 *  3º Problema - Copy method Practising
		 * 
		*/

		List <Double> listaDouble = new ArrayList<>();
		listaDouble.add(10.5);
		listaDouble.add(20.5);
		List <Number> listaNumber = new ArrayList<>();
		listaNumber.add(1);
		listaNumber.add(2);

		List <Object> listaObject = new ArrayList<>();
		// copy(listaDouble, listaNumber);	

		copy(listaDouble, listaObject);

		copy(listaNumber, listaObject);

		System.out.println("\nLista Number after copy:");
		printList(listaObject);
	}
	
	// private static double totalAreas(List <Shape> lista) {
	// Shape ou um subtipo de Shape
	private static double totalAreas(List <? extends Shape> lista) {
		double total = 0;
		for(Shape sh: lista) {
			total += sh.area();
		}
		return total;
	}

	private static <T> void copy (List<? extends T> source, List<? super T> destination) {
		for (T o : source) {
			destination.add(o);
		}
	}
	private static <T> void printList (List<T> list) {
		for (T o : list) {
			System.out.println(o);
		}
	}

}

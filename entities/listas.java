package entities;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class listas {
	
	public static void imprimirLista(List<Integer> numeros) {
		numeros.forEach(x -> System.out.println(x));
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		// lista de números inteiros
		List<Integer> inteiros = new ArrayList <Integer>();
		
		inteiros.add(1);
		inteiros.add(2);
		inteiros.add(3);
		inteiros.add(4);
		inteiros.add(5);
		inteiros.add(6);
		inteiros.add(7);
		inteiros.add(8);
		inteiros.add(9);
		inteiros.add(10);
		inteiros.add(11);
		inteiros.add(12);
		
		inteiros.add(0, 0);
		
		System.out.println("Tamanho da Lista : " + inteiros.size());
		
		imprimirLista(inteiros);
		System.out.println(inteiros.contains(10) ? "Sim, contém!" : "Não contém!");
		
		System.out.println("---------------------");
		inteiros.remove(0);
		
		imprimirLista(inteiros);
		
		System.out.println("---------------------");
		
		inteiros.removeIf(x -> x == 5);
		
		imprimirLista(inteiros);
		
		System.out.println("---------------------");
		
		inteiros.removeFirst();
		
		imprimirLista(inteiros);
		
		System.out.println("---------------------");
		
		inteiros.removeLast();
		
		imprimirLista(inteiros);
		
		System.out.println("---------------------");
		System.out.println("Index of 2 : " + inteiros.indexOf(2));
		System.out.println("Index of 0 : " + inteiros.indexOf(0));
		System.out.println("---------------------");
		
		List<Integer>numeros_pares = inteiros.stream().filter(x -> x % 2 == 0).collect(Collectors.toList());
		imprimirLista(numeros_pares);
		
		System.out.println("---------------------");
		int primeiro_nr_par = 
				inteiros.stream()
				.filter(x -> x % 2 == 0)
				.findFirst()
				.orElse(null);
				//.collect(Collectors.toList())
		;
		System.out.println("Primeiro Nº par encontrado : " + primeiro_nr_par);
	}

}

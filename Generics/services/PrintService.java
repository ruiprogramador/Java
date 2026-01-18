package Generics.services;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class PrintService<T extends Comparable<T>> implements Service<T> {
	
	//private List <Integer> lista_inteiros = new ArrayList<Integer>();
	private List <T> lista = new ArrayList<T>();

	/*@Override
	public void addValue(int value) {
		// TODO Auto-generated method stub
		this.lista_inteiros.add(value);
	}*/

	/*@Override
	public int first() {
		// TODO Auto-generated method stub
		if(this.lista_inteiros.getFirst() != null)
		{
			return this.lista_inteiros.getFirst();
		}else {
			throw new IllegalStateException("List is empty");
		}
	}*/

	/*@Override
	public void print() {
		Collections.sort(this.lista_inteiros);
		System.out.println(this.lista_inteiros);
	}*/

	@Override
	public void addValue(T value) {
		// TODO Auto-generated method stub
		this.lista.add(value);
	}

	@Override
	public T first() {
		// TODO Auto-generated method stub
		return this.lista.getFirst();
	}

	@Override
	public void print() {
		// TODO Auto-generated method stub
		Collections.sort(lista);
		System.out.println(this.lista);
	}

	@Override
	public T max(List<T> lista) {
		// TODO Auto-generated method stub
		// return Collections.max(lista);
		T max = lista.get(0);
		for(T item : lista) {
			if(item.compareTo(max) > 0) {
				max = item;
			}
		}
		return max;
	}

}

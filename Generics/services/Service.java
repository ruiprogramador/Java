package Generics.services;

import java.util.List;

public interface Service<T> {
	/*void addValue(int value);
	int first();
	void print();*/
	void addValue(T value);
	T first();
	void print();
	T max(List<T> lista);
}

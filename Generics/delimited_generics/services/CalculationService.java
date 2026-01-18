package Generics.delimited_generics.services;
import java.util.List;

import entities.exercises.orders.Product;

public class CalculationService {
    // public static Integer max(List<Integer> list) {
    // public static <T extends Comparable<T>> T max(List<T> list) {
	 public static <T extends Comparable<? super T>> T maxProductList(List<T> list) {
        if (list == null || list.isEmpty()) {
            throw new IllegalArgumentException("List cannot be null or empty");
        }

        T max = list.get(0);
        for (T num : list) {
            if (num.compareTo(max) > 0) {
                max = num;
            }
        }
        return max;
    }
}

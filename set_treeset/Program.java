/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package set_treeset;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import java.util.TreeSet;

/**
 *
 * @author rdam1
 */
public class Program {
    public static void main(String[] args) {
        // TreeSet can be used for sorted order / LinkedHashSet for insertion order
        Set<Integer> set = new HashSet<>();
        set.add(5);
        set.add(3);
        set.add(8);

        System.out.println("Set elements: " + set);
        System.out.println("Set contains 3: " + set.contains(3));

        for(Integer num : set) {
            System.out.println("Element: " + num);
        }

        Set<Integer> anotherSet = new TreeSet<>(Arrays.asList(7, 2, 9));
        Set<Integer> unionSet = new HashSet<>(set);

        unionSet.addAll(anotherSet);
        System.out.println("Union of sets: " + unionSet);

        Set<Integer> intersectionSet = new HashSet<>(set);
        intersectionSet.retainAll(anotherSet);
        System.out.println("Intersection of sets: " + intersectionSet);

        Set<Integer> differenceSet = new HashSet<>(set);
        differenceSet.removeAll(anotherSet);
        System.out.println("Difference of sets: " + differenceSet);
    }
}

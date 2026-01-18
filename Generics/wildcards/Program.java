package Generics.wildcards;

import java.util.ArrayList;
import java.util.List;

public class Program {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List <Object> myObjs = new ArrayList <Object> ();
		List <Integer> myNumbers = new ArrayList <Integer> ();
		// myObjs = myNumbers; // Compilation Error

		List <?> myObjs2 = new ArrayList <Object> ();
		List <Integer> myNumbers2 = new ArrayList <Integer> ();
		myObjs2 = myNumbers2; // No Compilation Error

		myNumbers2.add (100);
		myNumbers2.add (200);
		printList (myNumbers2);

		List<String> myStrings = new ArrayList <String> ();
		myStrings.add ("Hello");
		myStrings.add ("World");
		printList (myStrings);

	}

	public static void printList (List<?> list) {
		// list.add (100); // Compilation Error
		for (Object elem : list) {
			System.out.println (elem + " ");
		}
	}

}

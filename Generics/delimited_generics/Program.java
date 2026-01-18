package Generics.delimited_generics;
import Generics.delimited_generics.services.CalculationService;
import Generics.delimited_generics.entities.Product;

import java.io.BufferedReader;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class Program {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		String path = "C:\\tmp\\products.txt";

		List<Product> list = new ArrayList<>();
	

		try(BufferedReader br = new BufferedReader(new java.io.FileReader(path))){
			String line = br.readLine();
			while(line != null) {
				String[] fields = line.split(",");
				/*for(String str : fields) {
					System.out.println(str);
				}*/
				list.add(new Product(fields[0], Double.parseDouble(fields[1])));
				line = br.readLine();
			}
			Product maxProduct = CalculationService.maxProductList(list);
			System.out.println("Most expensive product: ");
			System.out.println(maxProduct);
		}
		catch (Exception e) {
			System.out.println("Error: " + e.getMessage());
		}
		
		sc.close();
	}

}

import java.util.Locale;
import java.util.Scanner;
import entities.ProductExercise;

public class first_exerc_poo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Locale.setDefault(Locale.US);
		
		try {
			Scanner sc = new Scanner(System.in);
			ProductExercise prod_exerc = new ProductExercise();
			System.out.println("Enter product data:");
			System.out.print("Name:");
			prod_exerc.product_name = sc.next();
			System.out.print("Price:");
			prod_exerc.price_product = sc.nextDouble();
			System.out.print("Quantity in stock:");
			prod_exerc.qty_product = sc.nextDouble();
			
			prod_exerc.showData();
			
			System.out.println("Enter the number of products to be added in stock:");
			prod_exerc.addProducts(sc.nextInt());
			
			prod_exerc.updatedData();
			
			System.out.println("Enter the number of products to be removed in stock:");
			prod_exerc.removeProducts(sc.nextInt());
			
			prod_exerc.updatedData();
			
			sc.close();
			
		}catch(Exception ex) {
			System.out.println("Enter valid information!");
		}
	}

}

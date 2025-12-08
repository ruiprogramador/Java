import java.util.Locale;

public class saida_dados_1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String first_product = "Computer";
		String second_product = "Office Desk";
		
		int age = 30;
		int code = 5280;
		char gender = 'F';
		
		double first_price = 2100.0;
		double second_price = 650.60;
		double measure = 53.234567;
		
		float third_price = 2200f;
		int fourth_price = 56;
		int fifth_price = 55;
		
		
		System.out.println("Products:");
		System.out.printf("%s, which price is $ %.2f\n", first_product, first_price);
		System.out.printf("%s, which price is $ %.2f\n\n", second_product, second_price);
		System.out.printf("Record: %d years old, code %d and gender : %c\n\n", age, code, gender);
		System.out.printf("Measure with 8 decimal places: %.8f\n", measure);
		System.out.printf("Rounded with 3 decimal places: %.3f\n", measure);
		
		Locale.setDefault(Locale.US);
		
		System.out.printf("Measure with 3 decimal places (US): %.3f\n", measure);
		
		double resultado = (double) fourth_price / fifth_price;
		
		System.out.printf("Resultado de %d / %d é : %f", fourth_price, fifth_price, resultado);
		
		
	}

}

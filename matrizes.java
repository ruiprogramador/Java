import java.util.Locale;
import java.util.Scanner;

public class matrizes {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		System.out.println("Matriz de quantos números?");
		int numero = sc.nextInt(), negative_numbers = 0;
		int[][] matriz = new int[numero][numero];
		String main_diagonal = "";
		for (int i = 0; i < numero; i++) {
            for (int j = 0; j < numero; j++) {
                matriz[i][j] = sc.nextInt();
                if(i == j) {
                	main_diagonal += matriz[i][j] + " ";
                }
                
                if(matriz[i][j] < 0) {
                	negative_numbers++;
                }
            }
        }
		System.out.println("Main diagonal:");
		System.out.println(main_diagonal);
		
		System.out.println("Negative Numbers = " + negative_numbers);
		
		sc.close();
	}

}

import java.util.Locale;
import java.util.Scanner;

public class first_exerc_estrutura_sequencial {

	public static void main(String[] args) {
		/*
		 * ---------------- 1º ----------------
		 * Faça um programa para ler dois valores inteiros, e depois mostrar na tela a soma desses números 
		 * com uma mensagem explicativa, conforme exemplos.
		 */
			/*try {
				int first_number, second_number;
				Scanner sc = new Scanner(System.in);
				first_number = sc.nextInt();
				sc.nextLine();
				second_number = sc.nextInt();
				sc.nextLine();
				System.out.printf("SOMA = %d\n", first_number + second_number);
				sc.close();
			}catch (Exception ex){
				System.out.println("Não introduziu um valor inteiro");
			}*/
		
		/*
		 * ---------------- 2º ----x------------
		 * Faça um programa para ler o valor do raio de um círculo, e depois mostrar o valor da área 
		 * deste círculo com quatro casas decimais conforme exemplos.
		 */
			/*try {
				Locale.setDefault(Locale.US);
				
				double raio_circulo, pi = 3.14159; //pi = Math.PI
				Scanner sc = new Scanner(System.in);
				raio_circulo = sc.nextDouble();
				System.out.printf("A = %.4f", pi * Math.pow(raio_circulo, 2));
				sc.close();
			}catch (Exception ex){
				System.out.println("Não introduziu um valor correto para o raio do círculo");
			}*/
		
		/*
		 * ---------------- 3º ----------------
		 * Fazer um programa para ler quatro valores inteiros A, B, C e D. A seguir, calcule e mostre a 
		 * diferença do produto de A e B pelo produto de C e D segundo a fórmula: 
		 * DIFERENCA = (A * B - C * D).
		 */
			/*int first_int_val, second_int_val, third_int_val, fourth_int_val;
			
			try {
				Scanner sc = new Scanner(System.in);
				first_int_val = sc.nextInt();
				sc.nextLine();
				second_int_val = sc.nextInt();
				sc.nextLine();
				third_int_val = sc.nextInt();
				sc.nextLine();
				fourth_int_val = sc.nextInt();
				sc.nextLine();
				System.out.printf("Diferença = %d\n", (first_int_val * second_int_val - third_int_val * fourth_int_val));
				sc.close();
			}catch (Exception ex){
				System.out.println("Não introduziu um valor inteiro");
			}*/
		/*
		 * ---------------- 4º ----------------
		 * Fazer um programa que leia o número de um funcionário, seu número de horas trabalhadas, o valor 
		 * que recebe por hora e calcula o salário desse funcionário. 
		 * A seguir, mostre o número e o salário do funcionário, com duas casas decimais.
		 */
			/*Locale.setDefault(Locale.US);
		
			int nr_func, nr_horas;
			double valor_hora;
			try {
				Scanner sc = new Scanner(System.in);
				nr_func = sc.nextInt();
				sc.nextLine();
				nr_horas = sc.nextInt();
				sc.nextLine();
				valor_hora = sc.nextDouble();
				sc.nextLine();
				System.out.printf("NUMBER = %d\n", nr_func);
				System.out.printf("SALARY = U$ %.2f\n", nr_horas * valor_hora);
				sc.close();
			}catch (Exception ex){
				System.out.println("Não introduziu um valor inteiro");
			}*/
		
		/*
		 * ---------------- 5º ----------------
		 * Fazer um programa para ler o código de uma peça 1, o número de peças 1, o valor unitário de 
		 * cada peça 1, o código de uma peça 2, o número de peças 2 e o valor unitário de cada peça 2. 
		 * Calcule e mostre o valor a ser pago.
		 */
			/*
			Locale.setDefault(Locale.US);
			
			//int nr_code_peca1, nr_pecas1, nr_code_peca2, nr_pecas2;
			//double valor_unit_peca1, valor_unit_peca2;
			
			int[] nr_code_peca = new int [2], nr_pecas = new int [2];
			double[] valor_unit_peca = new double [2];
			double total = 0;
			
			try {
				Scanner sc = new Scanner(System.in);
				for(int i = 0; i < 2; i++)
				{
					nr_code_peca[i] = sc.nextInt();
					nr_pecas[i] = sc.nextInt();
					valor_unit_peca[i] = sc.nextDouble();
					total += valor_unit_peca[i] * nr_pecas[i];
					sc.nextLine();
				}
				System.out.printf("VALOR A PAGAR: R$ %.2f\n", total);
				sc.close();
			}catch (Exception ex){
				System.out.println("Não introduziu um valor inteiro");
			}
			 */
		
		/*
		 	---------------- 6º ---------------- 
		 	Fazer um programa que leia três valores com ponto flutuante de dupla precisão: A, B e C. 
		 	Em seguida, calcule e mostre:
			a) a área do triângulo retângulo que tem A por base e C por altura.
			b) a área do círculo de raio C. (pi = 3.14159)
			c) a área do trapézio que tem A e B por bases e C por altura.
			d) a área do quadrado que tem lado B.
			e) a área do retângulo que tem lados A e B.
		*/
			Locale.setDefault(Locale.US);
			double a, b, c, pi = 3.14159;
			try {
				Scanner sc = new Scanner(System.in);
				a = sc.nextDouble();
				b = sc.nextDouble();
				c = sc.nextDouble();
				System.out.printf("TRIANGULO: %.3f\n", (a * c) / 2);
				System.out.printf("CIRCULO: %.3f\n", pi * Math.pow(c, 2));
				System.out.printf("TRAPEZIO: %.3f\n", ((a + b) * c) / 2);
				System.out.printf("QUADRADO: %.3f\n", Math.pow(b, 2));
				System.out.printf("RETANGULO: %.3f\n", a * b);
				sc.close();
			}catch (Exception ex){
				System.out.println("Não introduziu um valor numérico");
			}
	}

}

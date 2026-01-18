import java.util.InputMismatchException;
import java.util.Locale;
import java.util.Scanner;

public class main {
	
	public static final double PI = 3.14159; // constantes em java

	public static void main(String[] args) {
		
		/*Locale.setDefault(Locale.US);
		
		System.out.println("Good Evening!");
		System.out.print("Boa noite!");
		
		int y = 32; // Na memória RAM, vai armazenar na variável y o valor 32.
		double x = 256.1234;
		String nome = "Maria";
		System.out.println("Valor de y é : " + y);
		System.out.println("Valor de x é : " + x);
		System.out.printf("Valor de x (2 casas decimais) é : %.2f%n" ,  x);
		System.out.println("Valor de x (Sem casas decimais) : " + Math.round(x));
		System.out.println("Y " + "+" + " X" + " = " + (y+x) + "!");
		System.out.printf("%s tem %d anos e recebe %.2f reais \n", nome, y, x);*/
		
		/*try
		{
			Scanner sc = new Scanner(System.in);
			String ask_name = sc.next();
			int ask_age = sc.nextInt();
			char ask_gender = sc.next().charAt(0);
			//boolean ask_filhos = sc.nextBoolean();
			
			System.out.println("Diga o seu nome : " + ask_name);
			System.out.println("Qual a sua idade? R: " + ask_age);
			System.out.println("Qual o seu género? R: " + ask_gender);
			
			// System.out.println - Ao introduzir um número boolean, independente da língua, acerca , como .
			
			//System.out.println("Tem filhos? R: " + ask_filhos);
			sc.close();
		}catch(Exception ex) {
			System.out.println(ex.getMessage());
		}*/
		
		/*try
		{
			String first_message, second_message, third_message;
			int initial_value;
			
			x = sc.nextInt();
			sc.nextLine();
			first_message = sc.nextLine();
			second_message = sc.nextLine();
			third_message = sc.nextLine();
			
			System.out.printf("1ª Mensagem : %s\n", first_message);
			System.out.printf("2ª Mensagem : %s\n", second_message);
			System.out.printf("3ª Mensagem : %s\n", third_message);
			
		}catch(Exception ex) {
			System.out.println(ex.getMessage()); 
		}
		*/
		
		/*double nr_to_sqrt = Math.sqrt(2);
		double nr_to_pow = Math.pow(3, 3);
		double nr_to_abs = Math.abs(5);
		
		System.out.printf("Nr To Sqrt : %f\n", nr_to_sqrt);
		System.out.printf("Nr to Pow : %f\n", nr_to_pow);
		System.out.printf("Nr to Abs : %f\n", nr_to_abs);*/
		
		/*try
		{
			System.out.println("Que horas são?");
			Scanner sc = new Scanner(System.in);
			int horas = sc.nextInt();
			
			if(horas < 0 || horas > 24) {
				throw new Exception("Tem de introzir um valor entre 0 e 24!");
			}
			else if (horas >= 0 && horas <= 12) {
				System.out.println("Bom Dia!");
			}
			else if (horas > 12 && horas < 18) {
				System.out.println("Boa tarde!");
			}
			else if (horas >= 18 && horas <= 24) {
				System.out.println("Boa noite!");
			}else {
				throw new Exception("O valor definido tem de ser um número inteiro!");
			}
		}catch(Exception ex) {
			//System.out.println("Tem de introzir um valor entre 0 e 24!");
			if(ex instanceof InputMismatchException) {
				System.out.println("Tem de introzir um valor entre 0 e 24!");
			}else {
				System.out.println(ex.getMessage());
			}
		}*/
		
		/*try
		{
			System.out.println("Que horas são?");
			Scanner sc = new Scanner(System.in);
			int horas = sc.nextInt();
			
			switch (horas) {
			case horas < 0: {
				yield System.out.println("Tem de introzir um valor entre 0 e 24");
			}
			default:
				throw new IllegalArgumentException("Unexpected value: " + horas);
			}
		}catch(Exception ex) {
			//System.out.println("Tem de introzir um valor entre 0 e 24!");
			if(ex instanceof InputMismatchException) {
				System.out.println("Tem de introzir um valor entre 0 e 24!");
			}else {
				System.out.println(ex.getMessage());
			}
		}*/
		
		/*try
		{
			System.out.println("Qual o dia da semana?");
			Scanner sc = new Scanner(System.in);
			int dia_semana = sc.nextInt();
			String dia;
			switch (dia_semana) {
			case 1: {
				dia = "domingo";
				break;
			}
			case 2: {
				dia = "segunda";
				break;
			}
			case 3: {
				dia = "terça";
				break;
			}
			case 4: {
				dia = "quarta";
				break;
			}
			case 5: {
				dia = "quinta";
				break;
			}
			case 6: {
				dia = "sexta";
				break;
			}
			case 7: {
				dia = "sábado";
				break;
			}
			default:
				dia = "valor inválido";
			}
			System.out.println("Dia da Semana : " + dia);
		}catch(Exception ex) {
			if(ex instanceof InputMismatchException) {
				System.out.println("Tem de introzir um valor entre 1 e 7!");
			}else {
				System.out.println(ex.getMessage());
			}
		}*/
		
		/*int i = 0;
		while(i <= 10) {
			System.out.printf("I : %d\n", i);
			i++;
		}*/
		
		/*int numero_escolhido = 0;
		Scanner sc = new Scanner(System.in);
		System.out.println("Digite um número :");
		int numero_digitado = sc.nextInt(), soma = numero_digitado;
		while(numero_digitado != numero_escolhido) {
			System.out.println("Digite um número :");
			numero_digitado = sc.nextInt();
			soma += numero_digitado;
		}
		System.out.println("Soma dos números digitados : " + soma);
		sc.close();*/
		
		/*try
		{
			Scanner sc = new Scanner(System.in);
			System.out.println("Quantidade de Números que quer digitar :");
			int totais_digitados = sc.nextInt(), numero_digitado = 0, soma = numero_digitado;
			for(int contador = 0; contador < totais_digitados; contador++) {
				System.out.println("Digite um número : ");
				numero_digitado = sc.nextInt();
				soma += numero_digitado;
			}
			System.out.println("Soma dos números digitados : " + soma);
			sc.close();
		}catch(Exception ex) {
			System.out.println("Digite um número inteiro!");
		}*/
		
		/*try
		{
			Locale.setDefault(Locale.US);
			System.out.println("Digite a temperatura em Celcius:");
			Scanner sc = new Scanner(System.in);
			double celcius = sc.nextDouble();
			double formula = ((9 * celcius) / 5) + 32;
			System.out.printf("Equivalente em Fahrenheit : %.2f\n", formula);
			System.out.println("Deseja repetir? (s/n)");
			//char resposta = sc.toString().charAt(0);
			char resposta = sc.next().charAt(0);
			while(resposta != 'n') {
				System.out.println("Digite a temperatura em Celcius:");
				celcius = sc.nextDouble();
				formula = ((9 * celcius) / 5) + 32;
				System.out.printf("Equivalente em Fahrenheit : %.2f\n", formula);
				System.out.println("Deseja repetir? (s/n)");
				resposta = sc.next().charAt(0);
			}
			sc.close();
		}catch(Exception ex) {
			System.out.println("Digite um número!");
		}*/
		
		try
		{
			Locale.setDefault(Locale.US);
			System.out.println("Digite a temperatura em Celcius:");
			Scanner sc = new Scanner(System.in);
			double celcius = sc.nextDouble();
			double formula = ((9 * celcius) / 5) + 32;
			System.out.printf("Equivalente em Fahrenheit : %.2f\n", formula);
			System.out.println("Deseja repetir? (s/n)");
			//char resposta = sc.toString().charAt(0);
			char resposta = sc.next().charAt(0);
			do {
				System.out.println("Digite a temperatura em Celcius:");
				celcius = sc.nextDouble();
				formula = ((9 * celcius) / 5) + 32;
				System.out.printf("Equivalente em Fahrenheit : %.2f\n", formula);
				System.out.println("Deseja repetir? (s/n)");
				resposta = sc.next().charAt(0);
			}while(resposta != 'n');
			sc.close();
		}catch(Exception ex) {
			System.out.println("Digite um número!");
		}
	}

}

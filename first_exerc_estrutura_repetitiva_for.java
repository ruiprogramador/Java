import java.util.Locale;
import java.util.Scanner;

public class first_exerc_estrutura_repetitiva_for {

	public static void main(String[] args) {
		/*
		 	---------------- 1º ----------------
		 	Leia um valor inteiro X (1 <= X <= 1000). 
		 	Em seguida mostre os ímpares de 1 até X, um valor por linha, inclusive o X, 
		 	se for o caso.
		*/
			/*
				Scanner sc = new Scanner(System.in);
				System.out.print("Introduza um valor inteiro");
				int x = sc.nextInt();
				for(int i = 0; i <= x; i++) {
					if(!(i % 2 == 0)) {
						System.out.println(i);
					}
				}
			*/
		/*
		 	---------------- 2º ----------------
		 	Leia um valor inteiro N. Este valor será a quantidade de valores inteiros X que 
		 	serão lidos em seguida.
			Mostre quantos destes valores X estão dentro do intervalo [10,20] e quantos estão 
			fora do intervalo, mostrando essas informações conforme exemplo (use a palavra 
			"in" para dentro do intervalo, e "out" para fora do intervalo).
		*/
			/*
				Scanner sc = new Scanner(System.in);
				System.out.print("Introduza um valor inteiro para loop : ");
				int x = sc.nextInt(), count_in = 0, count_out = 0;
				for(int i = 0; i < x; i++) {
					int valor_introduzido = sc.nextInt();
					if(valor_introduzido >= 10 && valor_introduzido <= 20) {
						count_in++;
					}else {
						count_out++;
					}
					
				}
				System.out.printf("%d in", count_in);
				System.out.printf("\n%d out", count_out);
			*/
		/*
	 		---------------- 3º ----------------
		 	Leia 1 valor inteiro N, que representa o número de casos de teste que vem a 
		 	seguir. Cada caso de teste consiste de 3 valores reais, cada um deles com uma 
		 	casa decimal. Apresente a média ponderada para cada um destes conjuntos de 3 
		 	valores, sendo que o primeiro valor tem peso 2, o segundo valor tem peso 3 e o 
		 	terceiro valor tem peso 5.
		*/
			/*
				// ( ​(x1​⋅p1​) + (x2​⋅p2​) + (x3​⋅p3​) ) / (p1​+p2​+p3)
				// x1,x2,x3 - Valores​
				// p1, p2, p3 - pesos
				Locale.setDefault(Locale.US);
				Scanner sc = new Scanner(System.in);
				System.out.print("Introduza um valor inteiro para loop : ");
				int x = sc.nextInt(), peso1 = 2, peso2 = 3, peso3 = 5;
				double media = 0, soma = 0;
				for(int i = 0; i < x; i++) {
					media = 0;
					soma = 0;
					for(int j = 0; j < 3; j++) {
						System.out.printf("%dº até %d : ", i+1, j+1);
						double valor_introduzido = sc.nextDouble();
						switch (j+1) {
							case 1:
								soma += (peso1 * valor_introduzido);
								break;
							case 2:
								soma += (peso2 * valor_introduzido);
								break;
							case 3:
								soma += (peso3 * valor_introduzido);
								break;
							default:
								break;
						}
					}
					media += soma / (peso1 + peso2 + peso3);
					System.out.printf("Media = %.1f\n",  media); 
				}
				sc.close();
			*/
				
		/*
	 		---------------- 4º ----------------
		 	Fazer um programa para ler um número N. Depois leia N pares de números e mostre a 
		 	divisão do primeiro pelo segundo. Se o denominador for igual a zero, mostrar a 
		 	mensagem "divisao impossivel".
		*/
			/*
				Locale.setDefault(Locale.US);
				Scanner sc = new Scanner(System.in);
				System.out.print("Introduza um valor inteiro para loop : ");
				int x = sc.nextInt();
				double a = 0, b = 0;
				for(int i = 0; i < x; i++) {
					a = sc.nextInt();
					b = sc.nextInt();
					if(b == 0) {
						System.out.println("Divisão Impossível");
					}
					else{
						System.out.printf("Resultado : %.1f\n", a / b); 
					}
				}
			*/
		
		/*
	 		---------------- 5º ----------------
		 	Ler um valor N. Calcular e escrever seu respectivo fatorial. 
		 	Fatorial de N = N * (N-1) * (N-2) * (N-3) * ... * 1.
			Lembrando que, por definição, fatorial de 0 é 1.
		*/
			/*
				Locale.setDefault(Locale.US);
				Scanner sc = new Scanner(System.in);
				System.out.print("Introduza um valor inteiro para calcular fatorial : ");
				int x = sc.nextInt(), resultado = x;
				if(x <= 1) {
					System.out.printf("Fatorial de %d é : %d", 1, 1);
				}else {
					for(int i = resultado; i >= 2; i--) {
						resultado *= (i - 1);
					}
					System.out.printf("Fatorial de %d é : %d", x, resultado);
				}
			*/
		
		/*
	 		---------------- 6º ----------------
		 	Ler um número inteiro N e calcular todos os seus divisores.
		*/
			/*
				Scanner sc = new Scanner(System.in);
				System.out.print("Introduza um valor inteiro para calcular divisores : ");
				int x = sc.nextInt();
				for(int i = 1; i <= x; i++) {
					if(x % i == 0) {
						System.out.printf("%d\n", i);
					}
				}
			*/
		/*
	 		---------------- 7º ----------------
		 	Fazer um programa para ler um número inteiro positivo N. O programa deve então 
		 	mostrar na tela N linhas, começando de 1 até N. Para cada linha, mostrar o número 
		 	da linha, depois o quadrado e o cubo do valor, conforme exemplo.
		*/
				Scanner sc = new Scanner(System.in);
				System.out.print("Introduza um valor inteiro : ");	
				int linha = sc.nextInt();
				for(int i = 1; i <= linha; i++) {
					System.out.printf("%.0f %.0f %.0f\n", Math.pow(i, 1), Math.pow(i, 2), Math.pow(i, 3));
				}
	}

}

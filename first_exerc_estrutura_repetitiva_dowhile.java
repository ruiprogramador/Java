import java.util.Scanner;

public class first_exerc_estrutura_repetitiva_dowhile {

	public static void main(String[] args) {
		/*
		 	Escreva um programa que repita a leitura de uma senha até que ela seja válida. 
		 	Para cada leitura de senha incorreta informada, escrever a mensagem 
		 	"Senha Invalida". 
		 	Quando a senha for informada corretamente deve ser impressa a mensagem 
		 	"Acesso Permitido" e o algoritmo encerrado. 
		 	Considere que a senha correta é o valor 2002.
		*/
			/*
				Scanner sc = new Scanner(System.in);
				System.out.print("Informe a senha : ");
				String senha = sc.next();
				do{
					System.out.println("Senha Inválida!");
					System.out.print("Informe a senha : ");
					senha = sc.next();
				}while(!senha.equals("2002"));
				System.out.println("Acesso Permitido");
			*/
			
		/*
		 	Escreva um programa para ler as coordenadas (X,Y) de uma quantidade indeterminada
		 	de pontos no sistema cartesiano. 
		 	Para cada ponto escrever o quadrante a que ele pertence. 
		 	O algoritmo será encerrado quando pelo menos uma de duas coordenadas for 
		 	NULA (nesta situação sem escrever mensagem alguma).
		*/
			/*
				Scanner sc = new Scanner(System.in);
				int x = -1, y = -1;
				do {
					x = sc.nextInt();
					y = sc.nextInt();
					obterQuadrante(x, y);
				}while(x != 0 && y != 0);
				System.out.print("");
				sc.close();
			*/
		/*
		 	Um Posto de combustíveis deseja determinar qual de seus produtos tem a preferência
		 	de seus clientes. Escreva um algoritmo para ler o tipo de combustível abastecido 
		 	(codificado da seguinte forma: 1.Álcool 2.Gasolina 3.Diesel 4.Fim). Caso o 
		 	usuário informe um código inválido (fora da faixa de 1 a 4) deve ser solicitado um novo código (até
			que seja válido). 
			O programa será encerrado quando o código informado for o número 4. 
			Deve ser escrito a mensagem: "MUITO OBRIGADO" e a quantidade de clientes que 
			abasteceram cada tipo de combustível, conforme exemplo.
		*/
			int users_alcool = 0, users_gasolina = 0, users_diesel = 0;
			System.out.println(
				"Informe o tipo de combustível (1 - Alcool, 2 - Gasolina , 3 - Diesel) :"
			);
			Scanner sc = new Scanner(System.in);
			int valor_introduzido = -1;
			while(valor_introduzido != 4) {
				valor_introduzido = sc.nextInt();
				switch (valor_introduzido) {
					case 1:
						users_alcool++;
						break;
					case 2:
						users_gasolina++;
						break;
					case 3:
						users_diesel++;
						break;
					default:
						break;
				}
				System.out.println(
					"Informe o tipo de combustível (1 - Alcool, 2 - Gasolina , 3 - Diesel) :"
				);
			}
			System.out.println("MUITO OBRIGADO");
			System.out.printf("Alcool: %d\n", users_alcool);
			System.out.printf("Gasolina: %d\n", users_gasolina);
			System.out.printf("Diesel: %d\n", users_diesel);
			
	}
	public static void obterQuadrante(int x, int y) {
		try
		{
			String quadrante = "";
			if(x > 0 && y > 0) {
				quadrante = "primeiro";
			}else if (x > 0 && y < 0) {
				quadrante = "quarto";
			}else if (x < 0 && y < 0) {
				quadrante = "terceiro";
			}else if (x < 0 && y > 0) {
				quadrante = "segundo";
			}
			System.out.println(quadrante);
		}catch(Exception ex) {
			System.out.println("X e Y tem de ser um valor numérico!");
		}
	}
	
}

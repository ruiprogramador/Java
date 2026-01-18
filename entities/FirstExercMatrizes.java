package entities;

import java.util.Locale;
import java.util.Scanner;

public class FirstExercMatrizes {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		/*
			--------------- 1º Exercicio ---------------
			Fazer um programa para ler dois números inteiros M e N, e depois ler uma matriz de M linhas e N colunas
			contendo números inteiros, podendo haver repetições. Em seguida, ler um número inteiro X que pertence à
			matriz. Para cada ocorrência de X, mostrar os valores à esquerda, acima, à direita e abaixo de X, quando
			houver, conforme exemplo.
		*/
			System.out.println("Introduza o nº de linhas:");
			int linhas = sc.nextInt();
			System.out.println("Introduza o nº de colunas:");
			int colunas = sc.nextInt();
			int[][] matriz = new int [linhas][colunas];
			for(int i = 0; i < matriz.length; i++) {
				for(int j = 0; j < matriz[i].length; j++) {
					matriz[i][j] = sc.nextInt();
				}
			}
			System.out.println("Introduza a posição (linha, coluna)");
			int linha = sc.nextInt(), coluna = sc.nextInt();
			String left = "", right = "", up = "", down = "";
			foundPositions(matriz, linha, coluna, left, right, up, down);
			
			System.out.println("Introduza a posição (linha, coluna)");
			linha = sc.nextInt();
			coluna = sc.nextInt();
			left = "";
			right = "";
			up = "";
			down = "";
			foundPositions(matriz, linha, coluna, left, right, up, down);
			
		sc.close();
	}
	public static void foundPositions(
			int[][]matriz
			, int linha
			, int coluna
			, String left
			, String right
			, String down
			, String up
	) {
		for(int i = 0; i < matriz.length; i++) {
			for(int j = 0; j < matriz[i].length; j++) {
				if(i == linha && j == coluna) {
					if (j - 1 >= 0) {
						left += matriz[i][j - 1];
					}
					if(i - 1 >= 0) {
						up += matriz[i - 1][j];
					}
					if (j + 1 < matriz[i].length) {
						right += matriz[i][j + 1];
					}
					if (i + 1 < matriz[i].length) {
						down += matriz[i + 1][j];
					}
				}
			}
		}
		
		if(left != "")
		{
			System.out.println("Left: " + left);
		}
		if(right != "")
		{
			System.out.println("Right: " + right);
		}
		if(up != "")
		{
			System.out.println("Up: " + up);
		}
		if(down != "")
		{
			System.out.println("Down: " + down);
		}
	}
}

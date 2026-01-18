package entities;

import java.util.Locale;
import java.util.Scanner;

public class first_exerc_vetores {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		/*
		 	--------- 1º Exercício ---------
		 	Faça um programa para ler um nº inteiro positivo N (MÁX = 10) e depois N números
		 	inteiros e armazene-os num vetor. Em seguida, mostrar no ecrã todos os números 
		 	negativos lidos. 
		*/
			/*
				try{
					System.out.println("Quantos números vais digitar?");
					int nr_int = sc.nextInt();
					sc.nextLine();
					int[] vetor = new int[nr_int];
					
					for(int i = 0; i < nr_int; i++) {
						System.out.println("Digite um número : ");
						int num_to_vetor = sc.nextInt();
						vetor[i] = num_to_vetor;
					}
					System.out.println("NÚMEROS NEGATIVOS:");
					for(int i = 0; i < vetor.length; i++) {
						if(vetor[i] < 0) {
							System.out.println(vetor[i]);
						}
					}
				}catch(Exception ex) {
					System.out.println("Digite valores corretos!");
				}	
			*/		
		/*
		 	--------- 2º Exercício ---------
		 	Faça um programa para ler nome, idade, altura de N pessoas (MÁX = 5). Depois,
		 	mostrar no ecrã a altura média das pessoas, a percentagem das pessoas abaixo
		 	de 16 anos, bem como os nomes das pessoas caso houver.
		*/
			/*
				try{
					System.out.println("Quantas pessoas vais digitar?");
					int nr_pessoas = sc.nextInt();
					sc.nextLine();
					ExercVetoresPerson[] vetor_person = new ExercVetoresPerson[nr_pessoas];
					double soma_alturas = 0, nr_pessoas_less_16 = 0;
					for(int i = 0; i < nr_pessoas; i++) {
						System.out.printf("Dados da %dª pessoa: \n", i+1);
						System.out.println("Nome:");
						String nome = sc.nextLine();
						System.out.println("Idade:");
						int idade = sc.nextInt();
						System.out.println("Altura:");
						double altura = sc.nextDouble();
						sc.nextLine();
						vetor_person[i] = new ExercVetoresPerson(nome, idade, altura);
						
						soma_alturas += vetor_person[i].getAltura();
						
						if(vetor_person[i].getIdade() < 16) {
							nr_pessoas_less_16++;
						}
					}
						
					System.out.println("Altura Média Pessoas:");
					System.out.printf("%.2f\n", soma_alturas / vetor_person.length);
					
					double perc_pessoas_less_16 = 
							(nr_pessoas_less_16 / vetor_person.length) * 100;
					
					System.out.println("% Pessoas < 16 Anos:");
					System.out.printf("%.1f%", perc_pessoas_less_16);
					
					System.out.println("Pessoas com menos de 16 anos:");
					for(int i = 0; i < vetor_person.length; i++) {
						if(vetor_person[i].getIdade() < 16) {
							System.out.println(vetor_person[i].getNome());
						}
					}
				}catch(Exception ex) {
					System.out.println("Digite valores corretos!");
				}	
			*/	
		/*
		 	--------- 3º Exercício ---------
		 	Faça um programa para ler um conjunto de N nomes (MÁX = 5) de alunos, bem como as
		 	notas (MÁX = 10) que eles tiraram no 1º e 2º semestres. Cada uma dessas 
		 	informações será armazenada num vetor. Depois, mostrar no ecrã os nomes dos alunos
		 	aprovados, considerando aprovados aqueles cuja média das notas seja maior ou 
		 	igual a 6.0.
		*/
			/*
				try{
					System.out.println("Quantos alunos serão digitados?");
					int nr_students = sc.nextInt();
					sc.nextLine();
					ExercVetorsNotesStudents[] vetor_students = new ExercVetorsNotesStudents[nr_students];
					for(int i = 0; i < nr_students; i++) {
						System.out.printf("Digite nome, primeira e segunda nota do %dº aluno:\n", i+1);
						String nome = sc.nextLine();
						double first_note = sc.nextDouble();sc.nextLine();
						double second_note = sc.nextDouble();sc.nextLine();
						
						vetor_students[i] = new ExercVetorsNotesStudents(nome, first_note, second_note);
					}
					
					
					System.out.println("Alunos aprovados:");
					for(int i = 0; i < vetor_students.length; i++) {
						System.out.println(vetor_students[i].getStudentApproved());
					}
					
				}catch(Exception ex) {
					System.out.println("Digite valores corretos!");
				}
			*/
		
		/*
		 	--------- 4º Exercício ---------
		 	A dona de uma pousada de juventude possui 10 quartos para alugar para estudantes, sendo esses quartos 
		 	identificados pelos números de 0-9.
		 	Faça um programa que inicie todos os quartos a vazio e depois ler uma quantidade N representando o nº
		 	de estudantes que vão alugar quartos (1-10).
		 	Em seguida, registe o aluguel, informando o quarto que ele escolheu(0-9), o nome e o email do estudante.
		 	No final, o programa deve imprimir um relatório das ocupações (quarto, nome e email do estudante).
		*/
		
			
		
			
			int[] aluguer_quartos = new int[10];
			System.out.println("Quantos estudantes vão alugar os quartos?");
			int nr_students = sc.nextInt(); sc.nextLine();
			ExercVetoresAluguer[] alug = new ExercVetoresAluguer[nr_students];
			int quarto;
			for(int i = 0; i < nr_students; i++) {
				int j = i + 1;
				System.out.print("Rent #" + j + ":");
				System.out.println();
				System.out.print("Name:"); String name = sc.nextLine();
				System.out.print("Email:"); String email = sc.nextLine();
				System.out.print("Room:"); quarto = sc.nextInt();sc.nextLine();
				while(armazenaQuarto(quarto, aluguer_quartos) == true) {
					System.out.println("Quarto já se encontra alugado!");
					System.out.print("Room:"); quarto = sc.nextInt();sc.nextLine();
				}
				aluguer_quartos[i] = quarto;
				alug[i] = new ExercVetoresAluguer(name, email, quarto);
			}
			
			System.out.println("Busy Rooms:");
			for(int i = 0; i < alug.length; i++) {
				System.out.println(alug[i].toString());
			}
		
		sc.close();
	}
	
	public static boolean armazenaQuarto(int quarto, int quartos[]) {
		//var quarto_alugado = false;
		
		for (int q : quartos) {
			if(quartos[q] == quarto) {
				//quarto_alugado = true;
				//break;
				return true;
			}
		}
		return false;
		//return quarto_alugado;*/
	}

}

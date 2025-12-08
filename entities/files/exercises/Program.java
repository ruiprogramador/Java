package entities.files.exercises;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Program {

	@SuppressWarnings("resource")
	public static void main(String[] args) {
		/*
		 	Faça um programa que leia o caminho de um arquivo .csv contendo os dados de itens vendidos. 
		 	Cada item possui, separado por vírgulas, :
		 		-> Nome
		 		-> Preço Unitário
		 		-> Quantidade
		 	Deve gerar um novo arquivo com o nome de "summary.csv", localizado em uma subpasta com o 
		 	nome de "out" a partir da pasta original do arquivo de origem, contendo apenas o nome e
		 	o valor total para aquele item. 
		*/
		try{
			String file_path = "C:\\Exercism\\Folder Exercism\\";

			BufferedReader fr = new BufferedReader(new FileReader(file_path + "Sells.csv"));
			
			List<String> linhas = new ArrayList<>();

			String linha = fr.readLine();
			
			int contador = 1;
			while(linha != null) {
				if(contador != 1)
				{
					linhas.add(linha);
				}
				contador++;
				linha = fr.readLine();
			}
			
			boolean path_filename = new File(file_path .concat("\\out")).mkdir();
			if(path_filename == true) {
				File filename = new File(file_path .concat("\\out\\").concat("Summary.csv"));
				try(BufferedWriter bw = new BufferedWriter(new FileWriter(filename, true)))
				{
					for(String lin : linhas) {
						String[] linha_div = lin.split(",");
						String name = linha_div[0].trim().replace("\"", "");
						double price = Double.parseDouble(linha_div[1].trim().replace("\"", ""));
						int qty = Integer.parseInt(linha_div[2].trim().replace("\"", ""));
						System.out.println("Product : " + name + " Price : " + price + " Qty : " + qty);
						double total = price * qty;
						bw.write(name + "," + total); bw.newLine();
						/*BufferedWriter bw = null;
						if(filename.createNewFile()) {
							bw = new BufferedWriter(new FileWriter(filename, true));
							bw.write(name + "," + (price * qty)); bw.newLine();
						}else {
							bw = new BufferedWriter(new FileWriter(filename, true));
							bw.write(name + "," + (price * qty)); bw.newLine();
						}*/
					}
				}catch(Exception ex) {
					System.out.println(ex.getMessage());
				}
			}
			
		}catch(IOException ex){
			System.out.println(ex.getMessage());
		}finally {
			System.out.println("Terminou o programa!");
		}
		
	}

}

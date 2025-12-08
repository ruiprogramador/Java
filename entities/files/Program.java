package entities.files;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.FileAlreadyExistsException;
import java.util.Scanner;

public class Program {

	public static void main(String[] args) {
		/*File file = new File("C:\\Exercism\\texto_exemplo.txt");
		Scanner sc = null;
		try {
			sc = new Scanner(file);
			while (sc.hasNextLine()) {
				System.out.println(sc.nextLine());
			}
			// sc.close();
		} // catch(IOException ex) {
			// System.out.println("File Not Found!");
			// }
		catch (FileNotFoundException ex) {
			System.out.println("File Not Found!");
		} finally {
			if (sc != null)
				sc.close();
		}*/
		/*File file = new File("C:\\Exercism\\texto_exemplo.txt");
		try (BufferedReader rd = new BufferedReader(new FileReader(file))) {
			// BufferedReader rd = new BufferedReader(new FileReader(file));
			String line = rd.readLine();
			
			while(line != null) {
				System.out.println(line);
				line = rd.readLine();
			}
			rd.close();
		}catch(IOException ex) {
			System.out.println(ex.getMessage());
		}finally {
			System.out.println("Terminou o programa!");
		}*/
		
		/*File file = new File("C:\\Exercism\\texto_exemplo.txt");
		// FileWriter(file) - Zera o arquivo e acrescenta ao arquivo
		// FileWriter(file, true) - Acrescenta ao arquivo
		//try (BufferedWriter bw = new BufferedWriter(new FileWriter(file, true))) {
		//	StringBuilder sb = new StringBuilder();
		//	sb.append("Good afternoon!\n");
		//	sb.append("Good morning!\n");
		//	sb.append("Good Evening!\n");
		//	sb.append("Asas\n");
		//	bw.write(sb.toString());
		//	bw.close();
		//}catch(IOException ex) {
		//	System.out.println(ex.getMessage());
		//}finally {
		//	System.out.println("Terminou o programa!");
		//}
		
		//String[] novasLinhas = {
		//	"Linha 1\n"
		//	, "Linha 2\n"
		//	, "Linha 3\n"
		//};
		String[] novasLinhas = {
				"Linha 7"
				, "Linha 8"
				, "Linha 9"
			};
		
		try (BufferedWriter bw = new BufferedWriter(new FileWriter(file, true))) {
			// BufferedReader rd = new BufferedReader(new FileReader(file));
			StringBuilder sb = new StringBuilder();
			//for(int i = 0 ; i < novasLinhas.length; i++)
			//{
			//	sb.append(novasLinhas[i]);
			//}
			//bw.write(sb.toString());
			for(String linha : novasLinhas) {
				sb.append(linha);
				bw.newLine();
				bw.write(sb.toString());
				sb = new StringBuilder();
			}
			bw.close();
		}catch(IOException ex) {
			System.out.println(ex.getMessage());
		}finally {
			System.out.println("Terminou o programa!");
		}

		try (BufferedReader rd = new BufferedReader(new FileReader(file))) {
			String line = rd.readLine();
			
			while(line != null) {
				System.out.println(line);
				line = rd.readLine();
			}
			rd.close();
		}catch(IOException ex) {
			System.out.println(ex.getMessage());
		}finally {
			System.out.println("Terminou o programa!");
		}*/
		
		Scanner sc = new Scanner(System.in);
		try{
			System.out.println("Enter a folder path:");
			String file_path = sc.nextLine();
			File path = new File(file_path);
			
			File[] folders = path.listFiles(File::isDirectory);
			
			if (folders == null || folders.length == 0) {
			    System.out.println("No folders found.");
			} else {
			    System.out.println("Found " + folders.length + " folder(s).");

				System.out.println("Folders : ");	
				for(File file: folders) {
					System.out.println(file.getName());
				}
			}
			
			File[] files = path.listFiles(File::isFile);
			
			if (files == null || files.length == 0) {
			    System.out.println("No files found.");
			} else {
			    System.out.println("Found " + files.length + " file(s).");

				System.out.println("Files : ");	
				for(File file: files) {
					System.out.println(file.getName());
				}
			}
			
			boolean success = new File(file_path + "\\subdir").mkdir();
			System.out.println(success == true ? "Subdiretoria criada com sucesso!" : "Erro ao criar subdiretoria!");
			
		}catch(Exception ex) {
			ex.printStackTrace();
		}finally {
			if(sc != null) sc.close();
		}
	}

}

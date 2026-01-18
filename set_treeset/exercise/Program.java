package set_treeset.exercise;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.time.Instant;
import java.util.Date;
import java.util.HashSet;
import java.util.Locale;
import java.util.Scanner;
import java.util.Set;

/**
 *
 * @author rdam1
 */
public class Program {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
        /**
         * TODO Exercise:
         * 1. Um website regista um log de acessos dos utilizadores. Cada registo de log 
         * consiste no nome do utilizador e o instante do acesso em que o user acedou ao site
         * no padrão ISO 8601, separados por espaço. Exemplo: "alice 2024-06-01T10:15:30".
         * Faça um programa que leia uma lista de registos de log a partir de um ficheiro
         * e informe quantos utilizadores distintos acederam ao site.
         * Utilize um Set para armazenar os nomes dos utilizadores.
         */
        System.out.println("Enter the file path:");
        String filePath = sc.nextLine();
        try( BufferedReader br = new BufferedReader(new FileReader(filePath)) ) {
            String line = br.readLine();
            Set<Log> logs = new HashSet<>(); // HashSet é mais eficiente para este caso.
            while (line != null) {
                String[] parts = line.split(" ");
                String userName = parts[0];
                Date accessTime = Date.from(Instant.parse(parts[1]));

                /**
                 * Adiciona um novo log ao conjunto. Graças à implementação de equals e hashCode
                 * Na classe Log, apenas logs com nomes de utilizadores distintos serão armazenados.
                 */
                logs.add(new Log(userName, accessTime));
                line = br.readLine();
            }
            System.out.println("Number of distinct users: " + logs.size());
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
        sc.close();
    }

}

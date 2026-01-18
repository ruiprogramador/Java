package map.exercise;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.util.HashMap;

/**
 *
 * @author rdam1
 */
public class Program {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        /**
         * TODO Exercise - Election Vote Counting using Map
         * 1. Na contagem de votos de uma eleição, são gerados vários registos de 
         * votação contendo o nome do candidato e o número de votos que ele recebeu 
         * numa urna em formato .csv
         * Faça um programa que leia os registos de votação a partir dum arquivo e 
         * gere um relatório com o total de votos de cada candidato, em ordem
         * decrescente de votos.
         * Exemplo de arquivo .csv:
         *      Candidato   ,Votos
         *      Maria       ,250
         *      Alex Brown  ,200
         *      Bob Grey    ,150    
         *      Maria       ,300
         *      Alex Brown  ,250
         *      Bob Grey    ,350
         * Relatório esperado:
         *      Maria: 550
         *      Bob Grey: 500
         *      Alex Brown: 450
         */
        String path = "C:\\tmp\\election_votes.csv";
        HashMap<String, Integer> voteCount = new HashMap<>();
        try(BufferedReader br = new BufferedReader(new FileReader(path))){
            String line = br.readLine(); // Skip header
            while((line = br.readLine()) != null){
                String[] fields = line.split(",");
                String candidate = fields[0];
                int votes = Integer.parseInt(fields[1]);
                // Process votes per candidate
                voteCount.put(candidate, voteCount.getOrDefault(candidate, 0) + votes);
            }
        } catch (FileNotFoundException e){
            System.out.println("File not found: " + e.getMessage());
        } catch (Exception e){
            System.out.println("Error: " + e.getMessage());
        }

        System.out.println("Vote Count Report:");
        voteCount.entrySet().stream()
                .sorted((e1, e2) -> e2.getValue().compareTo(e1.getValue()))
                .forEach(entry -> 
                    System.out.println(entry.getKey() + ": " + entry.getValue())
                );
    }

}

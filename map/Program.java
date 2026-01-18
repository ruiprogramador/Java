package map;

import entities.exercises.orders.Product;
import java.util.HashMap;
import java.util.Map;

/**
 *
 * @author rdam1
 */
public class Program {
    public static void main(String[] args) {
        /**
         * Map - Coleção de pares chave/valor
         * Propriedades:
         * - Cada chave deve ser única
         * - Cada chave pode mapear para um único valor
         * - Permite acesso rápido aos valores através das chaves
         * - Implementações comuns: HashMap, TreeMap, LinkedHashMap
         * HashMap:
         * - Não mantém ordem dos elementos
         * - Operações rápidas (inserção, remoção, busca)
         * TreeMap:
         * - Mantém os elementos ordenados pela chave
         * - Operações um pouco mais lentas devido à ordenação
         * LinkedHashMap:
         * - Mantém a ordem de inserção dos elementos
         * - Operações rápidas
         */
        Map<String, String> cookies = new HashMap<>();
        cookies.put("user", "Maria");
        cookies.put("email", "maria123@gmail.com");
        cookies.put("phone", "99887766");
        cookies.put("phone", "88776655"); // Sobrescreve o valor associado à chave "phone"
        System.out.println("Size: " + cookies.size());
        System.out.println("Phone: " + cookies.get("phone"));

        System.out.println("Contains 'email' key: " + cookies.containsKey("email"));
        // remove
        cookies.remove("email");
        System.out.println("All cookies:");
        for (String key : cookies.keySet()) {
            System.out.println(key + ": " + cookies.get(key));
        }

        Map<Product, Double> stock = new HashMap<>();
        Product p1 = new Product("TV", 900.00);
        Product p2 = new Product("Notebook", 1200.00);
        Product p3 = new Product("Tablet", 400.00);

        stock.put(p1, 100.0);
        stock.put(p2, 200.0);
        stock.put(p3, 150.0);

        Product ps = new Product("TV", 900.00);
        System.out.println("Contains 'ps' key: " + stock.containsKey(ps));
        System.out.println("Stock of ps: " + stock.get(ps));

        for (Product key : stock.keySet()) {
            System.out.println(key.getName() + ": " + stock.get(key));
        }
    }
}

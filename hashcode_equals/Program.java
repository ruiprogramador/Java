package hashcode_equals;

import entities.exercises.orders.Client;
import java.time.LocalDate;

/**
 *
 * @author rdam1
 */
public class Program {

    public static void main(String[] args) {
        /**
         * HashCode and Equals
         * 
         * 1. Operações de comparação entre objetos
         * 2. Diferença entre eles
         *      2.1 Equals : compara o conteúdo dos objetos (Comparação lógica) 
         *          - Lento, resposta 100%
         *      2.2 HashCode : código numérico gerado a partir do conteúdo do objeto (Comparação física) 
         *          - Rápido, porém resposta positiva não é 100%
         * 3. Tipos comuns (String, Integer, Date, etc) já possuem os métodos equals e hashCode sobrescritos
         * 4. Para tipos customizados / classes personalizadas, devemos sobrescrever ambos os métodos 
         *      (Ir a Source -> Generate hashCode() and equals())
         * 
         * NOTA : Como o número inteiro retornado pelo hashCode não é único, podem ocorrer colisões
         *        ou seja, dois objetos diferentes podem retornar o mesmo valor de hashCode.
         *        Por isso, quando o hashCode de dois objetos é igual, devemos usar o método equals
         *        para verificar se os objetos são realmente iguais.
         */
        String a = "Maria";
        String b = "Maria";
        System.out.println("a.equals(b) : " + a.equals(b));
        System.out.println("a.hashCode() : " + a.hashCode());
        System.out.println("b.hashCode() : " + b.hashCode());
        String c = new String("Maria");
        System.out.println("a.equals(c) : " + a.equals(c));
        System.out.println("a.hashCode() : " + a.hashCode());
        System.out.println("c.hashCode() : " + c.hashCode());
        String d = "Joana";
        System.out.println("a.equals(d) : " + a.equals(d));
        System.out.println("a.hashCode() : " + a.hashCode());
        System.out.println("d.hashCode() : " + d.hashCode());
        
        Client c1 = new Client("Alex", "alex123@gmail.com", LocalDate.of(1990, 5, 15));
        Client c2 = new Client("Alex", "alex321@gmail.com", LocalDate.parse("1990-05-15"));
        Client c3 = new Client("Alex", "alex123@gmail.com", LocalDate.of(1990, 5, 15));
        System.out.println("\nc1.equals(c2) : " + c1.equals(c2));
        System.out.println("c1.hashCode() : " + c1.hashCode());
        System.out.println("c2.hashCode() : " + c2.hashCode());
        /*
            c1 e c3 não são iguais, revisar o método equals na classe Client
            Instâncias diferentes, mesmo com os mesmos dados, são consideradas diferentes
        */
        System.out.println("\nc1.equals(c3) : " + c1.equals(c3));
        System.out.println("c1.hashCode() : " + c1.hashCode());
        System.out.println("c3.hashCode() : " + c3.hashCode());
    }
}

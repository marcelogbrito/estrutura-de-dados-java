package maps;

import java.util.TreeMap;
import java.util.Map;

/**
 * Exemplo de uso de TreeMap em Java.
 * TreeMap é um mapa ordenado por chave.
 */
public class ExemploTreeMap {
    public static void main(String[] args) {
        Map<String, Integer> mapa = new TreeMap<>();
        // Adição de elementos
        mapa.put("C", 3);
        mapa.put("A", 1);
        mapa.put("B", 2);
        System.out.println("Elementos do TreeMap (ordenados por chave):");
        System.out.println(mapa);

        // Substituição de valor
        mapa.put("A", 10);
        System.out.println("\nApós substituir valor da chave 'A':");
        System.out.println(mapa);

        // Remoção de elemento
        mapa.remove("B");
        System.out.println("\nApós remover a chave 'B':");
        System.out.println(mapa);

        // Observação: TreeMap mantém os elementos sempre ordenados por chave.
    }
}

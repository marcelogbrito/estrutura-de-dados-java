package sets;

import java.util.HashSet;

/**
 * Exemplo de uso de HashSet em Java.
 * HashSet é um conjunto não ordenado, não permite elementos duplicados e possui busca rápida.
 */
public class ExemploHashSet {
    public static void main(String[] args) {
        HashSet<String> conjunto = new HashSet<>();
        // Adição de elementos
        conjunto.add("A");
        conjunto.add("B");
        conjunto.add("C");
        conjunto.add("A"); // duplicado, será ignorado
        System.out.println("Elementos do HashSet:");
        System.out.println(conjunto);

        // Remoção de elemento
        conjunto.remove("B");
        System.out.println("\nApós remover 'B':");
        System.out.println(conjunto);

        // Verificação de existência
        System.out.println("\nContém 'A'? " + conjunto.contains("A"));

        // Observação: HashSet não garante ordem dos elementos.
    }
}

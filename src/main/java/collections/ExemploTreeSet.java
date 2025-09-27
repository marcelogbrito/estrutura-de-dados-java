package collections;

import java.util.TreeSet;

/**
 * Exemplo de uso de TreeSet em Java.
 * TreeSet é um conjunto ordenado, não permite elementos duplicados e mantém ordem natural.
 */
public class ExemploTreeSet {
    public static void main(String[] args) {
        TreeSet<String> conjunto = new TreeSet<>();
        // Adição de elementos
        conjunto.add("Banana");
        conjunto.add("Maçã");
        conjunto.add("Laranja");
        System.out.println("Elementos do TreeSet:");
        System.out.println(conjunto);

        // Remoção de elemento
        conjunto.remove("Maçã");
        System.out.println("\nApós remover 'Maçã':");
        System.out.println(conjunto);

        // Substituição: não existe substituição direta, mas pode-se remover e adicionar
        conjunto.remove("Banana");
        conjunto.add("Abacaxi");
        System.out.println("\nApós remover 'Banana' e adicionar 'Abacaxi':");
        System.out.println(conjunto);

        // Alteração: não existe alteração direta, mas pode-se remover e adicionar o valor alterado
        conjunto.remove("Laranja");
        conjunto.add("Laranja Doce");
        System.out.println("\nApós alterar 'Laranja' para 'Laranja Doce':");
        System.out.println(conjunto);

        // Observação: TreeSet é ideal para coleções sem duplicidade e ordenadas automaticamente.
    }
}

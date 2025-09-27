package collections;

import java.util.ArrayList;

/**
 * Exemplo de uso de ArrayList em Java.
 * ArrayList é uma lista dinâmica, ideal para acesso rápido por índice e para quando o tamanho pode variar.
 */
public class ExemploArrayList {
    public static void main(String[] args) {
        ArrayList<String> lista = new ArrayList<>();
        // Adição de elementos
        lista.add("A");
        lista.add("B");
        lista.add("C");
        System.out.println("Elementos do ArrayList:");
        for (String item : lista) {
            System.out.println(item);
        }

        // Substituição de elemento (índice 1)
        lista.set(1, "Z");
        System.out.println("\nApós substituir o elemento do índice 1:");
        System.out.println(lista);

        // Remoção de elemento (por índice)
        lista.remove(0);
        System.out.println("\nApós remover o elemento do índice 0:");
        System.out.println(lista);

        // Remoção de elemento (por valor)
        lista.remove("C");
        System.out.println("\nApós remover o elemento 'C':");
        System.out.println(lista);

        // Alteração: adicionar novamente e modificar
        lista.add("Novo");
        lista.set(0, lista.get(0).toLowerCase());
        System.out.println("\nApós adicionar e alterar elementos:");
        System.out.println(lista);

        // Observação: ArrayList é eficiente para acesso e alteração por índice, mas remoções/inserções no meio podem ser custosas.
    }
}

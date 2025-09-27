package collections;

import java.util.LinkedList;

/**
 * Exemplo de uso de LinkedList em Java.
 * LinkedList é uma lista duplamente encadeada, eficiente para inserções e remoções nas extremidades.
 */
public class ExemploLinkedList {
    public static void main(String[] args) {
        LinkedList<Integer> lista = new LinkedList<>();
        // Adição de elementos
        lista.add(10);
        lista.add(20);
        lista.add(30);
        System.out.println("Elementos da LinkedList:");
        System.out.println(lista);

        // Adição no início e no fim
        lista.addFirst(5);
        lista.addLast(40);
        System.out.println("\nApós adicionar no início e fim:");
        System.out.println(lista);

        // Substituição de elemento (índice 2)
        lista.set(2, 99);
        System.out.println("\nApós substituir o elemento do índice 2:");
        System.out.println(lista);

        // Remoção do primeiro e do último
        lista.removeFirst();
        lista.removeLast();
        System.out.println("\nApós remover o primeiro e o último elemento:");
        System.out.println(lista);

        // Remoção por valor
        lista.remove(Integer.valueOf(20));
        System.out.println("\nApós remover o valor 20:");
        System.out.println(lista);

        // Observação: LinkedList é eficiente para manipulação nas extremidades, mas acesso por índice é mais lento que ArrayList.
    }
}

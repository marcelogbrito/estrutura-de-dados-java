package queues;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * Exemplo de uso de Deque em Java.
 * Deque permite inserção e remoção nas duas extremidades (fila dupla).
 */
public class ExemploDeque {
    public static void main(String[] args) {
        Deque<String> deque = new ArrayDeque<>();
        // Adição nas extremidades
        deque.addFirst("Início");
        deque.addLast("Fim");
        deque.addFirst("Novo Início");
        System.out.println("Elementos do Deque:");
        System.out.println(deque);

        // Remoção nas extremidades
        deque.removeFirst();
        deque.removeLast();
        System.out.println("\nApós remover nas extremidades:");
        System.out.println(deque);

        // Observação: Deque é útil para implementar pilhas e filas de forma flexível.
    }
}

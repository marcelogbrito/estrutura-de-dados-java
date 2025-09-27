package queues;

import java.util.PriorityQueue;

/**
 * Exemplo de uso de PriorityQueue em Java.
 * PriorityQueue é uma fila de prioridade, onde o menor elemento sempre é removido primeiro.
 */
public class ExemploPriorityQueue {
    public static void main(String[] args) {
        PriorityQueue<Integer> fila = new PriorityQueue<>();
        // Adição de elementos
        fila.add(30);
        fila.add(10);
        fila.add(20);
        System.out.println("Elementos da PriorityQueue:");
        System.out.println(fila);

        // Remoção do menor elemento
        System.out.println("\nRemovendo elementos em ordem de prioridade:");
        while (!fila.isEmpty()) {
            System.out.println(fila.poll());
        }

        // Observação: PriorityQueue é útil para algoritmos que precisam sempre do menor/maior elemento.
    }
}

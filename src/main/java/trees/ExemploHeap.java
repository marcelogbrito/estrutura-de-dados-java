package trees;

import java.util.PriorityQueue;

/**
 * Exemplo de uso de Heap em Java (usando PriorityQueue como min-heap).
 * Heap é uma estrutura de dados para acesso rápido ao menor (ou maior) elemento.
 */
public class ExemploHeap {
    public static void main(String[] args) {
        PriorityQueue<Integer> heap = new PriorityQueue<>();
        // Adição de elementos
        heap.add(5);
        heap.add(1);
        heap.add(3);
        System.out.println("Elementos do Heap (min-heap):");
        System.out.println(heap);

        // Remoção do menor elemento
        System.out.println("\nRemovendo elementos em ordem:");
        while (!heap.isEmpty()) {
            System.out.println(heap.poll());
        }

        // Observação: Heap é base para filas de prioridade e algoritmos de ordenação.
    }
}

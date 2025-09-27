package collections;

import java.util.LinkedList;
import java.util.Queue;

/**
 * Exemplo de uso de Queue em Java.
 * Queue é uma fila (FIFO), ideal para processamento em ordem de chegada.
 */
public class ExemploQueue {
    public static void main(String[] args) {
        Queue<Integer> fila = new LinkedList<>();
        // Adição de elementos (add)
        fila.add(100);
        fila.add(200);
        fila.add(300);
        System.out.println("Elementos da Queue:");
        System.out.println(fila);

        // Consulta do primeiro sem remover (peek)
        System.out.println("\nPrimeiro da fila (peek): " + fila.peek());

        // Remoção do primeiro (poll)
        Integer removido = fila.poll();
        System.out.println("\nElemento removido: " + removido);
        System.out.println("Fila após remoção:");
        System.out.println(fila);

        // Substituição/alteração: não é comum em filas, mas pode ser feito convertendo para LinkedList
        if (fila instanceof LinkedList) {
            LinkedList<Integer> lista = (LinkedList<Integer>) fila;
            lista.set(0, 999); // altera o próximo a sair
            System.out.println("\nApós alterar o próximo da fila:");
            System.out.println(fila);
        }

        // Remoção de elemento específico (não usual em filas, mas possível)
        fila.remove(300);
        System.out.println("\nApós remover o valor 300:");
        System.out.println(fila);

        // Observação: Queue é ideal para processamento sequencial, sempre removendo o primeiro.
    }
}

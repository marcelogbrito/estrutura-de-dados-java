package collections;

import java.util.Stack;

/**
 * Exemplo de uso de Stack em Java.
 * Stack é uma pilha (LIFO), ideal para cenários como desfazer operações.
 */
public class ExemploStack {
    public static void main(String[] args) {
        Stack<String> pilha = new Stack<>();
        // Adição de elementos (push)
        pilha.push("Primeiro");
        pilha.push("Segundo");
        pilha.push("Terceiro");
        System.out.println("Elementos da Stack:");
        System.out.println(pilha);

        // Consulta do topo sem remover (peek)
        System.out.println("\nTopo da pilha (peek): " + pilha.peek());

        // Substituição do topo
        pilha.pop();
        pilha.push("NovoTopo");
        System.out.println("\nApós substituir o topo:");
        System.out.println(pilha);

        // Remoção de elemento (pop)
        String removido = pilha.pop();
        System.out.println("\nElemento removido: " + removido);
        System.out.println("Pilha após remoção:");
        System.out.println(pilha);

        // Alteração de elemento interno (não usual, mas possível)
        pilha.set(0, pilha.get(0).toUpperCase());
        System.out.println("\nApós alterar elemento interno:");
        System.out.println(pilha);

        // Observação: Stack é ideal para acesso e remoção sempre pelo topo (LIFO).
    }
}

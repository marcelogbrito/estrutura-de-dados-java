package bitsets;

import java.util.BitSet;

/**
 * Exemplo de uso de BitSet em Java.
 * BitSet permite manipulação eficiente de bits.
 */
public class ExemploBitSet {
    public static void main(String[] args) {
        BitSet bits = new BitSet();
        // Ativando bits
        bits.set(0);
        bits.set(2);
        bits.set(4);
        System.out.println("Bits ativos:");
        System.out.println(bits);

        // Desativando bit
        bits.clear(2);
        System.out.println("\nApós limpar o bit 2:");
        System.out.println(bits);

        // Verificando bit
        System.out.println("\nBit 0 está ativo? " + bits.get(0));

        // Observação: BitSet é útil para flags, máscaras e algoritmos de baixo nível.
    }
}

package sets;

import java.util.EnumSet;

/**
 * Exemplo de uso de EnumSet em Java.
 * EnumSet é um conjunto otimizado para enums.
 */
public class ExemploEnumSet {
    enum Cor { VERMELHO, VERDE, AZUL }
    public static void main(String[] args) {
        EnumSet<Cor> cores = EnumSet.of(Cor.VERMELHO, Cor.AZUL);
        System.out.println("Elementos do EnumSet:");
        System.out.println(cores);

        // Adição de elemento
        cores.add(Cor.VERDE);
        System.out.println("\nApós adicionar VERDE:");
        System.out.println(cores);

        // Remoção de elemento
        cores.remove(Cor.AZUL);
        System.out.println("\nApós remover AZUL:");
        System.out.println(cores);

        // Observação: EnumSet é muito eficiente para enums, não permite elementos nulos.
    }
}

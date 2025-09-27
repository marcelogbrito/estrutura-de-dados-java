package maps;

import java.util.EnumMap;

/**
 * Exemplo de uso de EnumMap em Java.
 * EnumMap é um mapa otimizado para chaves do tipo enum.
 */
public class ExemploEnumMap {
    enum Dia { SEGUNDA, TERCA, QUARTA }
    public static void main(String[] args) {
        EnumMap<Dia, String> mapa = new EnumMap<>(Dia.class);
        // Adição de elementos
        mapa.put(Dia.SEGUNDA, "Trabalho");
        mapa.put(Dia.TERCA, "Estudo");
        mapa.put(Dia.QUARTA, "Lazer");
        System.out.println("Elementos do EnumMap:");
        System.out.println(mapa);

        // Substituição de valor
        mapa.put(Dia.TERCA, "Descanso");
        System.out.println("\nApós substituir valor da TERCA:");
        System.out.println(mapa);

        // Remoção de elemento
        mapa.remove(Dia.QUARTA);
        System.out.println("\nApós remover QUARTA:");
        System.out.println(mapa);

        // Observação: EnumMap é muito eficiente para enums.
    }
}

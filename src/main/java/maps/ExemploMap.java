package maps;

import java.util.HashMap;
import java.util.Map;

/**
 * Exemplo de uso de Map em Java.
 * Map armazena pares chave-valor, ideal para buscas rápidas por chave.
 */
public class ExemploMap {
    public static void main(String[] args) {
        Map<Integer, String> mapa = new HashMap<>();
        // Adição de elementos
        mapa.put(1, "Um");
        mapa.put(2, "Dois");
        mapa.put(3, "Três");
        System.out.println("Elementos do Map:");
        System.out.println(mapa);

        // Substituição de valor (chave 2)
        mapa.put(2, "Dois Modificado");
        System.out.println("\nApós substituir o valor da chave 2:");
        System.out.println(mapa);

        // Remoção de elemento (por chave)
        mapa.remove(1);
        System.out.println("\nApós remover a chave 1:");
        System.out.println(mapa);

        // Alteração de valor (concatenação)
        mapa.put(3, mapa.get(3) + "!");
        System.out.println("\nApós alterar o valor da chave 3:");
        System.out.println(mapa);

        // Verificação de existência de chave
        System.out.println("\nContém chave 2? " + mapa.containsKey(2));

        // Observação: Map é ideal para associar chaves únicas a valores, com acesso rápido.
    }
}

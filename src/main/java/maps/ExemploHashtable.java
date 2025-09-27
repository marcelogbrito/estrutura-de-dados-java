package maps;

import java.util.Hashtable;

/**
 * Exemplo de uso de Hashtable em Java.
 * Hashtable é um mapa antigo, sincronizado, não permite chaves ou valores nulos.
 */
public class ExemploHashtable {
    public static void main(String[] args) {
        Hashtable<String, Integer> tabela = new Hashtable<>();
        // Adição de elementos
        tabela.put("A", 1);
        tabela.put("B", 2);
        tabela.put("C", 3);
        System.out.println("Elementos do Hashtable:");
        System.out.println(tabela);

        // Substituição de valor
        tabela.put("A", 10);
        System.out.println("\nApós substituir valor da chave 'A':");
        System.out.println(tabela);

        // Remoção de elemento
        tabela.remove("B");
        System.out.println("\nApós remover a chave 'B':");
        System.out.println(tabela);

        // Observação: Hashtable é sincronizado, mas geralmente substituído por HashMap em novos projetos.
    }
}

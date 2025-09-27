package arrays;


/**
 * Exemplo de uso de arrays em Java.
 * Arrays são estruturas de tamanho fixo, ideais para acesso rápido por índice.
 */
public class ExemploArray {
    public static void main(String[] args) {
        // Criação de um array de inteiros
        int[] numeros = {1, 2, 3, 4, 5};
        System.out.println("Elementos do array:");
        for (int num : numeros) {
            System.out.println(num);
        }

        // Substituição de elemento (índice 2)
        numeros[2] = 99;
        System.out.println("\nApós substituição do elemento no índice 2:");
        for (int num : numeros) {
            System.out.println(num);
        }

        // "Remoção" em array: não existe remoção real, mas pode-se sobrescrever com valor padrão
        numeros[4] = 0;
        System.out.println("\nApós sobrescrever o último elemento (remoção lógica):");
        for (int num : numeros) {
            System.out.println(num);
        }

        // Alteração de valor
        numeros[0] += 10;
        System.out.println("\nApós alterar o primeiro elemento:");
        for (int num : numeros) {
            System.out.println(num);
        }

        // Observação: arrays não permitem redimensionamento após criados.
    }
}

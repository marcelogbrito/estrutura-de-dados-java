package trees;

import java.util.HashMap;
import java.util.Map;

/**
 * Exemplo simples de Trie (árvore de prefixos) para busca de palavras.
 */
public class ExemploTrie {
    static class TrieNode {
        Map<Character, TrieNode> filhos = new HashMap<>();
        boolean fimDePalavra = false;
    }

    static class Trie {
        TrieNode raiz = new TrieNode();

        // Adiciona palavra
        void inserir(String palavra) {
            TrieNode atual = raiz;
            for (char c : palavra.toCharArray()) {
                atual = atual.filhos.computeIfAbsent(c, k -> new TrieNode());
            }
            atual.fimDePalavra = true;
        }

        // Busca palavra
        boolean buscar(String palavra) {
            TrieNode atual = raiz;
            for (char c : palavra.toCharArray()) {
                atual = atual.filhos.get(c);
                if (atual == null) return false;
            }
            return atual.fimDePalavra;
        }

        // Remove palavra (simplificado)
        boolean remover(String palavra) {
            return remover(raiz, palavra, 0);
        }
        private boolean remover(TrieNode node, String palavra, int i) {
            if (i == palavra.length()) {
                if (!node.fimDePalavra) return false;
                node.fimDePalavra = false;
                return node.filhos.isEmpty();
            }
            char c = palavra.charAt(i);
            TrieNode filho = node.filhos.get(c);
            if (filho == null) return false;
            boolean deveRemover = remover(filho, palavra, i+1);
            if (deveRemover) node.filhos.remove(c);
            return node.filhos.isEmpty() && !node.fimDePalavra;
        }
    }

    public static void main(String[] args) {
        Trie trie = new Trie();
        trie.inserir("casa");
        trie.inserir("carro");
        System.out.println("Buscar 'casa': " + trie.buscar("casa"));
        System.out.println("Buscar 'carro': " + trie.buscar("carro"));
        System.out.println("Buscar 'cachorro': " + trie.buscar("cachorro"));
        trie.remover("casa");
        System.out.println("Buscar 'casa' após remoção: " + trie.buscar("casa"));
    }
}

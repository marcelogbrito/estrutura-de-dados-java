package graphs;

import java.util.*;

/**
 * Exemplo simples de implementação de grafo não direcionado usando lista de adjacência.
 */
public class ExemploGraph {
    static class Grafo {
        private Map<Integer, List<Integer>> adj = new HashMap<>();

        // Adiciona vértice
        public void addVertice(int v) {
            adj.putIfAbsent(v, new ArrayList<>());
        }

        // Adiciona aresta
        public void addAresta(int v1, int v2) {
            adj.get(v1).add(v2);
            adj.get(v2).add(v1);
        }

        // Remove aresta
        public void removeAresta(int v1, int v2) {
            adj.get(v1).remove((Integer) v2);
            adj.get(v2).remove((Integer) v1);
        }

        // Remove vértice
        public void removeVertice(int v) {
            for (int vizinho : adj.get(v)) {
                adj.get(vizinho).remove((Integer) v);
            }
            adj.remove(v);
        }

        // Exibe o grafo
        public void print() {
            for (var entry : adj.entrySet()) {
                System.out.println(entry.getKey() + ": " + entry.getValue());
            }
        }
    }

    public static void main(String[] args) {
        Grafo g = new Grafo();
        g.addVertice(1);
        g.addVertice(2);
        g.addVertice(3);
        g.addAresta(1, 2);
        g.addAresta(2, 3);
        System.out.println("Grafo inicial:");
        g.print();

        g.removeAresta(1, 2);
        System.out.println("\nApós remover aresta 1-2:");
        g.print();

        g.removeVertice(3);
        System.out.println("\nApós remover vértice 3:");
        g.print();
    }
}

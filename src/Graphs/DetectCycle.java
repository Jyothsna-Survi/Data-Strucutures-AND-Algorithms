package Graphs;

import java.util.ArrayList;
import java.util.List;

public class DetectCycle {

    // ---------- UNDIRECTED GRAPH ----------
    private static boolean dfsUndirected(int node, int parent, List<List<Integer>> g, boolean[] visited) {
        visited[node] = true;

        for (int nei : g.get(node)) {
            if (!visited[nei]) {
                if (dfsUndirected(nei, node, g, visited)) return true;
            } else if (nei != parent)
                return true;
        }
        return false;
    }

    public static boolean hasCycleUndirected(List<List<Integer>> g, int n) {
        boolean[] visited = new boolean[n];

        for (int i = 0; i < n; i++)
            if (!visited[i])
                if (dfsUndirected(i, -1, g, visited))
                    return true;

        return false;
    }

    // ---------- DIRECTED GRAPH ----------
    private static boolean dfsDirected(int node, List<List<Integer>> g, int[] state) {
        state[node] = 1; // visiting

        for (int nei : g.get(node)) {
            if (state[nei] == 1) return true;
            if (state[nei] == 0 && dfsDirected(nei, g, state)) return true;
        }

        state[node] = 2; // done
        return false;
    }

    public static boolean hasCycleDirected(List<List<Integer>> g, int n) {
        int[] state = new int[n];
        for (int i = 0; i < n; i++)
            if (state[i] == 0)
                if (dfsDirected(i, g, state))
                    return true;

        return false;
    }

    public static void main(String[] args) {

        // Undirected Graph
        List<List<Integer>> undirected = new ArrayList<>();
        for (int i = 0; i < 4; i++) undirected.add(new ArrayList<>());
        undirected.get(0).add(1);
        undirected.get(1).add(0);
        undirected.get(1).add(2);
        undirected.get(2).add(1);
        undirected.get(2).add(0); // creates cycle
        undirected.get(0).add(2);

        System.out.println("Undirected Cycle: " + hasCycleUndirected(undirected, 4));

        // Directed Graph
        List<List<Integer>> directed = new ArrayList<>();
        for (int i = 0; i < 4; i++) directed.add(new ArrayList<>());
        directed.get(0).add(1);
        directed.get(1).add(2);
        directed.get(2).add(0); // cycle

        System.out.println("Directed Cycle: " + hasCycleDirected(directed, 4));
    }
}

package Graphs;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class TopologicalSort {

    public static int[] topoSort(int n, int[][] edges) {
        List<List<Integer>> g = new ArrayList<>();
        for (int i = 0; i < n; i++) g.add(new ArrayList<>());

        int[] indegree = new int[n];

        for (int[] e : edges) {
            g.get(e[0]).add(e[1]);
            indegree[e[1]]++;
        }

        Queue<Integer> q = new LinkedList<>();
        for (int i = 0; i < n; i++)
            if (indegree[i] == 0)
                q.offer(i);

        int[] topo = new int[n];
        int idx = 0;

        while (!q.isEmpty()) {
            int node = q.poll();
            topo[idx++] = node;

            for (int nei : g.get(node)) {
                indegree[nei]--;
                if (indegree[nei] == 0)
                    q.offer(nei);
            }
        }
        return topo;
    }

    public static void main(String[] args) {
        int n = 4;
        int[][] edges = {{0,1}, {0,2}, {1,3}, {2,3}};

        int[] order = topoSort(n, edges);

        System.out.print("Topological Order: ");
        for (int x : order) System.out.print(x + " ");
    }
}


package Graph.TopoSort;

import java.util.*;

public class topologicalSort {

    static void dfs(int node, List<List<Integer>> adj,
                    boolean[] visited, Stack<Integer> stack) {

        visited[node] = true;

        for (int neighbor : adj.get(node)) {
            if (!visited[neighbor]) {
                dfs(neighbor, adj, visited, stack);
            }
        }

        // Push after all neighbors are completed
        stack.push(node);
    }

    static ArrayList<Integer> topoSort(int V, List<List<Integer>> adj) {

        boolean[] visited = new boolean[V];
        Stack<Integer> stack = new Stack<>();

        for (int i = 0; i < V; i++) {
            if (!visited[i]) {
                dfs(i, adj, visited, stack);
            }
        }

        ArrayList<Integer> result = new ArrayList<>();

        while (!stack.isEmpty()) {
            result.add(stack.pop());
        }

        return result;
    }

    public static void main(String[] args) {

        int n = 6;

        int[][] edges = {
                {5, 0},
                {5, 2},
                {2, 3},
                {3, 1},
                {4, 1},
                {4, 0}
        };

        List<List<Integer>> graph = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            graph.add(new ArrayList<>());
        }

        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];

            graph.get(u).add(v);
        }

        ArrayList<Integer> res = topoSort(n, graph);

        System.out.println(res);
    }
}

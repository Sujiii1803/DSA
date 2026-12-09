package Graph.TopoSort;

import java.util.*;

public class kahnsAlgorithm {

    static ArrayList<Integer> topoSort(int V, List<List<Integer>> adj) {

        int[] indegree = new int[V];

        // Step 1: Calculate indegree of every node
        for (int i = 0; i < V; i++) {
            for (int neighbor : adj.get(i)) {
                indegree[neighbor]++;
            }
        }

        // Step 2: Add nodes with indegree 0 to queue
        Queue<Integer> queue = new LinkedList<>();

        for (int i = 0; i < V; i++) {
            if (indegree[i] == 0) {
                queue.add(i);
            }
        }

        ArrayList<Integer> result = new ArrayList<>();

        // Step 3: Process the queue
        while (!queue.isEmpty()) {

            int node = queue.poll();
            result.add(node);

            // Step 4: Remove the effect of this node
            for (int neighbor : adj.get(node)) {

                indegree[neighbor]--;

                // Step 5: If indegree becomes 0
                if (indegree[neighbor] == 0) {
                    queue.add(neighbor);
                }
            }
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
            graph.get(edge[0]).add(edge[1]);
        }

        ArrayList<Integer> res = topoSort(n, graph);

        System.out.println(res);
    }
}
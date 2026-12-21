package Graph.ShortestDistance.Algorithms;
import java.util.*;

public class DAG {
        public int[] shortestPath(int V, int E, int[][] edges) {

            // 1. Build weighted adjacency list
            List<List<int[]>> adj = new ArrayList<>();

            for (int i = 0; i < V; i++) {
                adj.add(new ArrayList<>());
            }

            for (int[] edge : edges) {
                int u = edge[0];
                int v = edge[1];
                int wt = edge[2];

                adj.get(u).add(new int[]{v, wt});
            }

            // 2. Get topological ordering
            Stack<Integer> stack = new Stack<>();
            boolean[] visited = new boolean[V];

            for (int i = 0; i < V; i++) {
                if (!visited[i]) {
                    dfs(i, adj, stack, visited);
                }
            }

            // 3. Initialize distances
            int[] dist = new int[V];
            Arrays.fill(dist, Integer.MAX_VALUE);

            // Source node
            dist[0] = 0;

            // 4. Process nodes in topological order
            while (!stack.isEmpty()) {

                int node = stack.pop();

                if (dist[node] != Integer.MAX_VALUE) {

                    for (int[] neigh : adj.get(node)) {

                        int v = neigh[0];
                        int wt = neigh[1];

                        if (dist[node] + wt < dist[v]) {
                            dist[v] = dist[node] + wt;
                        }
                    }
                }
            }

            // 5. Convert unreachable nodes to -1
            for (int i = 0; i < V; i++) {
                if (dist[i] == Integer.MAX_VALUE) {
                    dist[i] = -1;
                }
            }

            return dist;
        }

        // DFS-based Topological Sorting
        public void dfs(int node, List<List<int[]>> adj,
                        Stack<Integer> stack, boolean[] visited) {

            visited[node] = true;

            for (int[] neigh : adj.get(node)) {

                int v = neigh[0];

                if (!visited[v]) {
                    dfs(v, adj, stack, visited);
                }
            }

            stack.push(node);
        }
}

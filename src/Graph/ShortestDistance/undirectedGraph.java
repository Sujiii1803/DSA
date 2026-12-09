package Graph.ShortestDistance;
import java.util.*;

public class undirectedGraph {
        public int[] shortestPath(int V, int[][] edges, int src) {

            // 1. Build adjacency list
            List<List<Integer>> adj = new ArrayList<>();

            for (int i = 0; i < V; i++) {
                adj.add(new ArrayList<>());
            }

            // 2. Add undirected edges
            for (int[] edge : edges) {

                int u = edge[0];
                int v = edge[1];

                adj.get(u).add(v);
                adj.get(v).add(u);
            }

            // 3. Initialize distance array
            int[] dist = new int[V];
            Arrays.fill(dist, -1);

            // 4. Initialize queue
            Queue<Integer> q = new LinkedList<>();

            dist[src] = 0;
            q.offer(src);

            // 5. BFS
            while (!q.isEmpty()) {

                int node = q.poll();

                for (int neigh : adj.get(node)) {

                    if (dist[neigh] == -1) {

                        dist[neigh] = dist[node] + 1;

                        q.offer(neigh);
                    }
                }
            }

            return dist;
        }
}

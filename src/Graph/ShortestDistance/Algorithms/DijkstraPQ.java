package Graph.ShortestDistance.Algorithms;
import java.util.*;

public class DijkstraPQ {
        public ArrayList<Integer> dijkstra(ArrayList<ArrayList<ArrayList<Integer>>> adj, int src) {

            int V = adj.size();

            int[] dist = new int[V];
            Arrays.fill(dist, Integer.MAX_VALUE);

            PriorityQueue<int[]> pq = new PriorityQueue<>(
                    (a, b) -> a[1] - b[1]
            );

            dist[src] = 0;
            pq.offer(new int[]{src, 0});

            while (!pq.isEmpty()) {

                int[] curr = pq.poll();

                int node = curr[0];
                int distance = curr[1];

                if (distance > dist[node]) {
                    continue;
                }

                for (ArrayList<Integer> edge : adj.get(node)) {

                    int neighbor = edge.get(0);
                    int weight = edge.get(1);

                    int newDist = distance + weight;

                    if (newDist < dist[neighbor]) {

                        dist[neighbor] = newDist;

                        pq.offer(new int[]{neighbor, newDist});
                    }
                }
            }

            ArrayList<Integer> ans = new ArrayList<>();

            for (int d : dist) {
                ans.add(d);
            }

            return ans;
        }
}

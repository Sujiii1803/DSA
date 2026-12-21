package Graph.ShortestDistance.Leetcode;
import java.util.*;

//743
public class networkDelayTime {
        public int networkDelayTime(int[][] times, int n, int k) {
            List<List<int[]>> adj = new ArrayList<>();

            for( int i = 0 ; i <= n; i++ ){
                adj.add( new ArrayList<>() );
            }

            for( int[] time : times ){
                int u = time[0];
                int v = time[1];
                int wt = time[2];

                adj.get(u).add( new int[]{v,wt});
            }

            PriorityQueue<int[]> pq = new PriorityQueue<>(
                    (a,b) -> a[1] - b[1]
            );

            pq.offer( new int[]{k,0});

            int[] dist = new int[n+1];
            Arrays.fill( dist, Integer.MAX_VALUE );
            dist[k] = 0;

            while( !pq.isEmpty() ){
                int[] edge = pq.poll();

                int u = edge[0];
                int distance = edge[1];

                if( distance > dist[u] ){
                    continue;
                }

                for( int[] neigh : adj.get(u) ){
                    int v = neigh[0];
                    int wt = neigh[1];

                    if( distance + wt < dist[v] ){
                        dist[v] = distance + wt;

                        pq.offer( new int[]{v,distance+wt});
                    }
                }
            }
            int ans = 0;

            for (int i = 1; i <= n; i++) {
                if (dist[i] == Integer.MAX_VALUE) {
                    return -1;
                }

                ans = Math.max(ans, dist[i]);
            }

            return ans;
        }
}

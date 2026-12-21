package Graph.ShortestDistance.Leetcode;
import java.util.*;

public class cheapestFlightsWithinKStops {
    class Solution {
        public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {
            int[] dist = new int[n];
            Arrays.fill( dist, Integer.MAX_VALUE );

            dist[src] = 0;

            for( int i = 0; i <= k; i++ ){
                int[] temp = dist.clone();
                for( int[] edge : flights ){
                    int u = edge[0];
                    int v = edge[1];
                    int wt = edge[2];

                    if( dist[u] != Integer.MAX_VALUE && dist[u] + wt < temp[v] ){
                        temp[v] = dist[u] + wt;
                    }
                }
                dist = temp;
            }

            if( dist[dst] == Integer.MAX_VALUE ){
                return -1;
            }
            return dist[dst];
        }
    }
}

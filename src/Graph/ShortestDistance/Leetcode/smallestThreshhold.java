package Graph.ShortestDistance.Leetcode;
import java.util.*;

public class smallestThreshhold {
    class Solution {
        public int findTheCity(int n, int[][] edges, int distanceThreshold) {
            int[][] dist = new int[n][n];
            for( int[] d : dist )
                Arrays.fill( d, Integer.MAX_VALUE );


            for( int[] edge : edges ){
                int u = edge[0];
                int v = edge[1];
                int wt = edge[2];

                dist[u][v] = wt;
                dist[v][u] = wt;
            }

            for( int i = 0; i < n; i++ ){
                dist[i][i] = 0;
            }

            for( int k  = 0; k < n; k++ ){
                for( int i = 0; i < n; i++ ){
                    for( int j = 0; j < n; j++ ){
                        if( dist[i][k] != Integer.MAX_VALUE &&  dist[k][j] != Integer.MAX_VALUE ){
                            dist[i][j] = Math.min( dist[i][j] , dist[k][j] + dist[i][k] );
                        }
                    }
                }
            }

            int countCity = Integer.MAX_VALUE;
            int city = -1;

            for( int i = 0; i < n; i++ ){
                int count = 0;
                for( int j = 0; j < n; j++ ){
                    if( dist[i][j] <= distanceThreshold ){
                        count++;
                    }
                }
                if( count <= countCity ){
                    countCity = count;
                    city = i;
                }
            }
            return city;
        }
    }
}

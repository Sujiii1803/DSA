package Graph.Leetcode;
import java.util.*;

//310
public class MinimumHeightTree {
        public List<Integer> findMinHeightTrees(int n, int[][] edges) {
            if( n == 1 ){
                return List.of(0);
            }

            List<List<Integer>> adj = new ArrayList<>();

            for( int i = 0; i < n; i++ ){
                adj.add( new ArrayList<>() );
            }

            int[] degree = new int[n];

            for( int[] edge : edges ){
                int u =  edge[0];
                int v = edge[1];

                adj.get(u).add(v);
                adj.get(v).add(u);

                degree[u]++;
                degree[v]++;
            }

            Queue<Integer> q = new ArrayDeque<>();

            for( int i = 0; i < n; i++ ){
                if( degree[i] == 1 ){
                    q.add(i);
                }
            }

            int remaining = n;

            while( remaining > 2 ){
                int size = q.size();
                remaining -= size;


                for( int i = 0; i < size; i++ ){
                    int leaf = q.poll();
                    for( int neig : adj.get(leaf) ){
                        degree[neig]--;

                        if( degree[neig] == 1 ){
                            q.offer(neig);
                        }
                    }
                }
            }
            return new ArrayList<>(q);
        }
}

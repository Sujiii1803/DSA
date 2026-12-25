package Graph.MST;

import java.util.*;

public class primsAlgo {
        public int primMST(ArrayList<ArrayList<ArrayList<Integer>>> adj) {

            PriorityQueue<int[]> pq = new PriorityQueue<>((a,b) -> a[0] - b[0] );
            pq.offer( new int[]{0,0} );

            boolean[] visited = new boolean[adj.size()];
            int sum = 0;

            while( !pq.isEmpty() ){
                int[] edge = pq.poll();

                int wt = edge[0];
                int node = edge[1];

                if( visited[node] == true ){
                    continue;
                }

                visited[node] = true;

                sum +=wt;
                for( ArrayList<Integer> neigh : adj.get(node) ){
                    int adj_wt = neigh.get(1);
                    int adj_node = neigh.get(0);

                    if( !visited[adj_node] ){
                        pq.offer( new int[]{adj_wt,adj_node});
                    }
                }
            }
            return sum;
        }
}

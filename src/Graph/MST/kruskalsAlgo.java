package Graph.MST;
import java.util.*;

public class kruskalsAlgo {
        static int[] parent;

        static int find(int x) {
            if (parent[x] != x)
                parent[x] = find(parent[x]);   // path compression
            return parent[x];
        }

        static int kruskalMST(int V, int[][] edges) {
            Arrays.sort(edges, (a, b) -> Integer.compare(a[2], b[2]));

            parent = new int[V];
            for (int i = 0; i < V; i++) parent[i] = i;

            int total = 0, count = 0;
            for (int[] e : edges) {
                int rootU = find(e[0]);
                int rootV = find(e[1]);

                if (rootU != rootV) {          // no cycle
                    parent[rootU] = rootV;     // merge
                    total += e[2];
                    if (++count == V - 1) break;
                }
            }
            return total;
        }

        public static void main(String[] args) {
            // {u, v, weight}  A=0, B=1, C=2, D=3
            int[][] edges = {{0,2,1}, {1,2,2}, {0,1,4}, {1,3,5}, {2,3,8}};
            System.out.println(kruskalMST(4, edges));   // 8
        }
}

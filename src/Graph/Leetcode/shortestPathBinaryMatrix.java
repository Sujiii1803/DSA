package Graph.Leetcode;
import java.util.*;

//1091
public class shortestPathBinaryMatrix {
    class Solution {
        public int shortestPathBinaryMatrix(int[][] grid) {
            int n = grid.length;

            if( grid[0][0] == 1 || grid[n-1][n-1] == 1 ){
                return -1;
            }

            Queue<int[]> q = new ArrayDeque<>();
            q.add( new int[]{0,0} );
            grid[0][0] = 1;

            int length = 1;

            int[] dr = { -1,-1,-1,0,0,1,1,1 };
            int[] dc = { -1,0,1,-1,1,-1,0,1 };

            while( !q.isEmpty() ){
                int size = q.size();

                for( int j = 0; j < size; j++ ){
                    int[] edge = q.poll();

                    int r = edge[0];
                    int c  = edge[1];

                    if( r == n-1 && c == n- 1){
                        return length;
                    }

                    for( int i = 0; i < 8; i++ ){
                        int nr = dr[i] + r;
                        int nc = dc[i] + c;

                        if( nr >= 0 && nr < n && nc >=0 && nc < n && grid[nr][nc] == 0){
                            grid[nr][nc] = 1;

                            q.offer( new int[]{nr,nc});
                        }
                    }
                }
                length++;
            }
            return -1;
        }
    }
}

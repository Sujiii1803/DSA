package Graph.Leetcode;


import java.util.ArrayDeque;
import java.util.Queue;

class Solution {
    public int numEnclaves(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;

        for( int i = 0; i < n; i++ ){
            for( int j = 0; j < m; j++ ){
                if( i == 0 || j == 0 || i == n - 1 || j == m - 1 ){
                    if( grid[i][j] == 1 ){
                        dfs( grid,i,j);
                    }
                }
            }
        }
        int count = 0;
        for( int i = 0; i < n; i++ ){
            for( int j = 0; j < m; j++ ){
                if( grid[i][j] == 1 ){
                    count++;
                }
            }
        }
        return count;
    }
    public void dfs( int[][] grid, int r, int c ){
        grid[r][c] = 0;

        int[] dr = { -1,1,0,0};
        int[] dc = {0,0,-1,1};

        for( int i = 0; i <4; i++ ){
            int nr = dr[i] + r;
            int nc = dc[i] + c;

            if( nr >= 0 && nc >= 0 && nr < grid.length &&  nc < grid[0].length &&
                grid[nr][nc] == 1 ){
                dfs(grid,nr,nc);
            }
        }
    }
}
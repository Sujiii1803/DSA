package Graph.Leetcode;
import java.util.*;
class maxAreaOfIsland {
    public int maxAreaOfIsland(int[][] grid) {
        int maxArea = 0;

        for( int i = 0; i < grid.length; i++ ){
            for( int j = 0; j < grid[0].length; j++ ){
                if( grid[i][j] == 1 ){
                    int area = dfs( grid,i,j);
                    maxArea = Math.max( area,maxArea );
                }
            }
        }
        return maxArea;
    }
    public int dfs( int[][] grid,int r,int c){
        grid[r][c] = 0;

        int[] dr = { -1,1,0,0};
        int[] dc = {0,0,-1,1};

        int count = 1;

        for( int i = 0; i <4; i++ ){
            int nr = dr[i] + r;
            int nc = dc[i] + c;

            if( nr >= 0 && nc >= 0 && nr < grid.length &&  nc < grid[0].length &&
                grid[nr][nc] == 1 ){
                count = count + dfs(grid,nr,nc);
            }
        }
        return count;
    }
}
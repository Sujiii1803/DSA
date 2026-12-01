package Graph.Leetcode;
import java.util.*;

//207
public class courseSchedule{
        public boolean canFinish(int numCourses, int[][] prerequisites) {
            List<List<Integer>> adj = new ArrayList<>();

            for( int i = 0; i < numCourses; i++ ){
                adj.add( new ArrayList<>() );
            }

            int[] indegree = new int[numCourses];

            for( int[] edge : prerequisites ){
                int course = edge[0];
                int need = edge[1];

                adj.get(need).add(course);
                indegree[course]++;
            }

            Queue<Integer> q = new ArrayDeque<>();

            for( int i = 0; i < numCourses; i++ ){
                if( indegree[i] == 0 ){
                    q.add( i );
                }
            }

            int count = 0;

            while( !q.isEmpty() ){
                int node = q.poll();
                count++;

                for( int neigh : adj.get(node) ){

                    indegree[neigh]--;

                    if( indegree[neigh] == 0 ){
                        q.add(neigh);
                    }
                }
            }
            return count == numCourses;

        }
}

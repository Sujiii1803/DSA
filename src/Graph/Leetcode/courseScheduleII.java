package Graph.Leetcode;
import java.util.*;

//210
public class courseScheduleII {
        public int[] findOrder(int numCourses, int[][] prerequisites) {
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

            ArrayList<Integer> result = new ArrayList<>();

            Queue<Integer> q = new ArrayDeque<>();

            for( int i = 0 ; i < numCourses; i++ ){
                if( indegree[i] == 0 ){
                    q.add(i);
                }
            }

            while( !q.isEmpty() ){
                int node = q.poll();
                result.add(node);

                for( int neig : adj.get(node) ){
                    indegree[neig]--;
                    if(indegree[neig] == 0 ){
                        q.add(neig);
                    }
                }

            }
            if (result.size() != numCourses) {
                return new int[0];
            }
            int[] ans = new int[numCourses];

            for (int i = 0; i < numCourses; i++) {
                ans[i] = result.get(i);
            }

            return ans;
        }

}

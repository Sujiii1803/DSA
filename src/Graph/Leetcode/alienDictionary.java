package Graph.Leetcode;
import java.util.*;

public class alienDictionary {
        public String findOrder(String[] words) {
            List<List<Integer>> adj  = new ArrayList<>();
            int n = words.length;

            for( int i = 0 ; i < 26; i++ ){
                adj.add( new ArrayList<>() );
            }

            int[] indegree = new int[26];
            boolean[] present = new boolean[26];

            int unique = 0;

            for( String word : words ){
                for( char ch : word.toCharArray() ){
                    if( !present[ch - 'a'] ){
                        unique++;
                        present[ ch - 'a' ] = true;
                    }
                }
            }

            for( int i = 0; i < n-1; i++ ){
                String s1 = words[i];
                String s2 = words[i+1];

                int len = Math.min( s1.length(),s2.length() );

                if( s1.length() > s2.length() && s1.startsWith(s2) ){
                    return "";
                }

                for( int j = 0; j < len; j++ ){
                    if( s1.charAt(j) != s2.charAt(j) ){
                        int u = s1.charAt(j) - 'a';
                        int v = s2.charAt(j) - 'a';

                        adj.get(u).add(v);
                        indegree[v]++;

                        break;
                    }
                }

            }
            Queue<Integer> q = new ArrayDeque<>();

            for( int i = 0; i < 26; i++ ){
                if( indegree[i] == 0 && present[i] ){
                    q.add(i);
                }
            }

            StringBuilder ans = new StringBuilder();

            while( !q.isEmpty() ){
                int node = q.poll();
                ans.append( (char)(node + 'a') );

                for( int neigh : adj.get(node) ){
                    indegree[neigh]--;
                    if( indegree[neigh] == 0 ){
                        q.add(neigh);
                    }
                }
            }
            if( ans.length() != unique ){
                return "";
            }
            return ans.toString();
        }
}

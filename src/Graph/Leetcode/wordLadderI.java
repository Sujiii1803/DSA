package Graph.Leetcode;
import java.util.*;

//127
public class wordLadderI {

        public int ladderLength(String beginWord, String endWord, List<String> wordList) {
            Set<String> set = new HashSet<>(wordList);
            if( !set.contains(endWord) ){
                return 0;
            }

            int count = 1;
            Queue<String> q = new ArrayDeque<>();
            q.offer( beginWord );

            while( !q.isEmpty() ){
                int size = q.size();
                for( int i = 0; i < size; i++ ){
                    String word = q.poll();

                    if( word.equals(endWord) ){
                        return count;
                    }
                    char[] arr = word.toCharArray();
                    for( int j = 0; j < arr.length; j++ ){
                        char original = arr[j];
                        for( char ch = 'a'; ch <= 'z'; ch++ ){
                            arr[j] = ch;

                            String newWord = new String(arr);

                            if( set.contains(newWord) ){
                                q.offer(newWord);
                                set.remove( newWord );
                            }
                        }
                        arr[j] = original;
                    }
                }
                count++;
            }
            return 0;
        }

}


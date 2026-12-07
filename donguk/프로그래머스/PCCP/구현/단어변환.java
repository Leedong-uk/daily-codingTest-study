
package donguk.프로그래머스.PCCP.구현;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;

public class 단어변환 {
    static class Solution{
        public int solution(String begin, String target, String[] words){
            HashMap<String, ArrayList<String>> dic = new HashMap<>();
            HashMap<String, Boolean> visited = new HashMap<>();
            HashMap<String, Integer> map = new HashMap<>();
            ArrayDeque<String> q = new ArrayDeque<>();

            // 모든 단어 먼저 등록
            dic.put(begin, new ArrayList<>());
            visited.put(begin, false);
            map.put(begin, 0);

            for(int i = 0; i < words.length; i++){
                dic.put(words[i], new ArrayList<>());
                visited.put(words[i], false);
                map.put(words[i], 0);
            }

            // 단어끼리 연결
            for(int i = 0; i < words.length; i++){
                for(int j = 0; j < words.length; j++){
                    if(i == j)
                        continue;

                    int diff = 0;

                    for(int k = 0; k < words[i].length(); k++){
                        if(words[i].charAt(k) != words[j].charAt(k))
                            diff++;
                    }

                    if(diff == 1)
                        dic.get(words[i]).add(words[j]);
                }
            }

            // begin과 words 연결
            for(int i = 0; i < words.length; i++){
                int diff = 0;

                for(int j = 0; j < begin.length(); j++){
                    if(begin.charAt(j) != words[i].charAt(j))
                        diff++;
                }

                if(diff == 1)
                    dic.get(begin).add(words[i]);
            }

            // target이 words에 없으면 변환 불가능
            if(!dic.containsKey(target))
                return 0;

            // BFS
            q.add(begin);
            visited.put(begin, true);

            while(!q.isEmpty()){
                String current = q.poll();
                int value = map.get(current);

                if(current.equals(target))
                    return value;

                for(String next : dic.get(current)){
                    if(visited.get(next))
                        continue;

                    visited.put(next, true);
                    map.put(next, value + 1);
                    q.add(next);
                }
            }

            return 0;
        }
    }

    public static void main(String[] args){
        Solution sol = new Solution();

        String begin1 = "hit";
        String target1 = "cog";
        String[] words1 = {"hot", "dot", "dog", "lot", "log", "cog"};

        String begin2 = "hit";
        String target2 = "cog";
        String[] words2 = {"hot", "dot", "dog", "lot", "log"};

        System.out.println(sol.solution(begin1, target1, words1));
        System.out.println(sol.solution(begin2, target2, words2));
    }
}

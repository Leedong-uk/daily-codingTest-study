package donguk.프로그래머스.PCCP.해시;

import java.util.HashMap;
import java.util.Set;

public class 완주하지못한선수 {
    static class Solution{
        public String solution(String[] participant, String[] completion){
            String answer = "";
            HashMap<String, Integer> dic = new HashMap<>();

            for(String p : participant){
                dic.putIfAbsent(p, 0);
                dic.put(p, dic.get(p) + 1);
            }

            for(String c : completion){
                int v = dic.get(c) - 1;
                if(v== 0){
                    dic.remove(c);
                }else{
                    dic.put(c, v);
                }
            }

            for (String key : dic.keySet()) {
                answer = key;
                break;
            }

            return answer;
        }
    }

    public static void main(String[] args) {
        Solution sol = new Solution();

        String[] participant1 = {"leo", "kiki", "eden"};
        String[] completion1 = {"eden", "kiki"};

        String[] participant2 = {"marina", "josipa", "nikola", "vinko", "filipa"};
        String[] completion2 = {"josipa", "filipa", "marina", "nikola"};

        String[] participant3 = {"mislav", "stanko", "mislav", "ana"};
        String[] completion3 = {"stanko", "ana", "mislav"};

        System.out.println(sol.solution(participant1, completion1));
        System.out.println(sol.solution(participant2, completion2));
        System.out.println(sol.solution(participant3, completion3));

    }
}

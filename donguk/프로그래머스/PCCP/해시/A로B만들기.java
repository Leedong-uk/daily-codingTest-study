package donguk.프로그래머스.PCCP.해시;

import java.util.HashMap;

public class A로B만들기 {
    static class Solution{
        public int solution(String before,String after){
            int answer = 1;
            HashMap<Character,Integer> dic = new HashMap<>();

            for(int i =0; i<before.length(); i++){
                char ch = before.charAt(i);
                dic.putIfAbsent(ch, 0);
                dic.put(ch, dic.get(ch) + 1);
            }

            for(int i = 0 ; i<after.length();i++){
                char ch = after.charAt(i);

                if(dic.get(ch) == null || dic.get(ch)<=0)
                    return 0;

                dic.put(ch, dic.get(ch) - 1);
            }

            return answer;
        }
    }

    public static void main(String[] args){
        Solution sol = new Solution();

        String before1 = "olleh";
        String after1 = "hello";

        String before2 = "allpe";
        String after2 = "apple";

        System.out.println(sol.solution(before1, after1));
        System.out.println(sol.solution(before2, after2));

    }
}

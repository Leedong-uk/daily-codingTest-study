package donguk.프로그래머스.PCCP.해시;

import java.util.HashSet;

public class 중복된문자제거 {
    static class Solution{
        public String solution(String my_string){
            String answer = "";
            HashSet<Character> dic = new HashSet<>();
            StringBuilder sb = new StringBuilder();

            for(int i = 0 ; i <my_string.length(); i ++){
                char ch = my_string.charAt(i);
                if(!dic.isEmpty()&& dic.contains(ch))
                    continue;

                dic.add(ch);
                sb.append(ch);
            }

            answer = sb.toString();
            return answer;
        }
    }

    public static void main(String[] args){
        Solution sol = new Solution();

        String my_string1 = "people";
        String my_string2 = "We are the world";

        System.out.println(sol.solution(my_string1));
        System.out.println(sol.solution(my_string2));
    }
}

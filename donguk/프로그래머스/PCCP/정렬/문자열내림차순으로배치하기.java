package donguk.프로그래머스.PCCP.정렬;

import java.util.ArrayList;

public class 문자열내림차순으로배치하기 {
    static class Solution{
        public String solution(String s){
            String answer = "";
//            a-> 97, A->65
            StringBuilder sb = new StringBuilder();

            for(int i = s.length()-1; i>=0 ; i--){
                char ch = s.charAt(i);
                sb.append(ch);
            }
            answer = sb.toString();

            return answer;
        }
    }

    public static void main(String[] args){
        Solution sol = new Solution();

        String s = "Zbcdefg";

        System.out.println(sol.solution(s));
    }
}

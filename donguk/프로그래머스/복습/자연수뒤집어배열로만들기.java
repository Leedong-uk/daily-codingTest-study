package donguk.프로그래머스.복습;

import java.util.ArrayList;
import java.util.Arrays;

public class 자연수뒤집어배열로만들기 {
    static class Solution{
        public int[] solution(long n){
            int[] answer ;
            String num = String.valueOf(n);
            answer = new int[num.length()];

            for( int i = num.length()-1; i>=0; i--){
                char ch = num.charAt(i);
                answer[num.length()-1-i] = ch-'0';
            }

            return answer;
        }
    }

    public static void main(String[] args){
        Solution sol = new Solution();

        long n = 12345;

        System.out.println(Arrays.toString(sol.solution(n)));
    }
}

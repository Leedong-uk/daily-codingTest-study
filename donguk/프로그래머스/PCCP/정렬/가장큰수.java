package donguk.프로그래머스.PCCP.정렬;

import java.util.ArrayList;

public class 가장큰수 {
    static class Solution{
        public String solution(int[] numbers){
            ArrayList<String> tmp = new ArrayList<>();
            for(int x : numbers){
                tmp.add(String.valueOf(x));
            }

            tmp.sort((a, b) -> (b + a).compareTo(a + b));

            StringBuilder sb = new StringBuilder();

            for(String s : tmp){
                sb.append(s);
            }
            return sb.toString();
        }
    }

    public static void main (String [] args){
        Solution sol = new Solution();

        int[] numbers1 = {6, 10, 2};
        int[] numbers2 = {3, 30, 34, 5, 9};

        System.out.println(sol.solution(numbers1));
        System.out.println(sol.solution(numbers2));
    }
}

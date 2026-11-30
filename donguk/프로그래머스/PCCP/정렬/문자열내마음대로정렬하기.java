package donguk.프로그래머스.PCCP.정렬;

import java.util.ArrayList;
import java.util.Arrays;

public class 문자열내마음대로정렬하기 {
    static class Solution{
        public String[] solution(String[] strings, int n){
            String[] answer = new String[strings.length];
            ArrayList<String> tmp = new ArrayList<>();

            for(String s : strings)
                tmp.add(s);

            tmp.sort((a, b) ->{

                if(a.charAt(n) - b.charAt(n) == 0){
                    return a.compareTo(b);
                }

                return a.charAt(n) - b.charAt(n);
            });

            for(int i =0; i<answer.length;i++){
                answer[i] = tmp.get(i);
            }

            return answer;
        }
    }

    public static void main(String[] args) {
        Solution sol = new Solution();

        String[] strings1 = {"sun", "bed", "car"};
        int n1 = 1;
        String[] strings2 = {"abce", "abcd", "cdx"};
        int n2 = 2;

        System.out.println(Arrays.toString(sol.solution(strings1,n1)));
        System.out.println(Arrays.toString(sol.solution(strings2,n2)));
    }
}

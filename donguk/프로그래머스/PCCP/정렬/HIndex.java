package donguk.프로그래머스.PCCP.정렬;

import java.util.Arrays;

public class HIndex {
    static class Solution{
        public int solution (int[] citations) {
            int answer = 0;
            Arrays.sort(citations);

            for(int i = 0; i < citations.length;i++){
                int h = citations.length-i;
                if (citations[i] >= h) {
                    answer = h;
                }

            }

            return answer;
        }
    }

    public static void main(String[]args){
        Solution sol = new Solution();

        int[] citations = {3, 0, 6, 1, 5};

        System.out.println(sol.solution(citations));
    }
}

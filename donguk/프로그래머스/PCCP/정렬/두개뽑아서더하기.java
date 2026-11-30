package donguk.프로그래머스.PCCP.정렬;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class 두개뽑아서더하기 {
    static class Solution {
        static int[] number;
        Set<Integer> numSet;
        public int[] solution(int[] numbers) {
            int[] answer;
            numSet = new HashSet<>();
            number = numbers;
            comb(0, 0,new int[2]);

            answer = numSet.stream()
                    .mapToInt(x-> x)
                    .sorted()
                    .toArray();

            return answer;
        }

        public void comb ( int cnt, int start, int[] tmp){
            if(cnt == 2){
                int newNum = tmp[0]+tmp[1];
                numSet.add(newNum);
                return;
            }

            for(int i = start ; i<number.length; i++){
//                System.out.println("i: " + i + " cnt: " + cnt);
                tmp[cnt] =number[i];
                comb(cnt + 1,i+1, tmp);
            }

        }
    }

    public static void main (String[] args){
        Solution sol = new Solution();

        int[] numbers1 = {2, 1, 3, 4, 1};
        int[] numbers2 = {5,0,2,7};

        System.out.println(Arrays.toString(sol.solution(numbers1)));
        System.out.println(Arrays.toString(sol.solution(numbers2)));

    }
}

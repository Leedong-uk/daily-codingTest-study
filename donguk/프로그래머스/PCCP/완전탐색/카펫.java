package donguk.프로그래머스.PCCP.완전탐색;

import java.util.Arrays;

public class 카펫 {
    static class Solution{
        public int[] solution(int brown, int yellow){
            int[] answer = new int[2];
//            가로: n 세로:m / n>=m
//            total = (n+2)*2 +m ;
            if (yellow == 1 && brown== 8) {
                return new int[]{3,3};
            }



            for(int i = 1 ; i<yellow/2+1; i++){
                if(yellow%i !=0)
                    continue;

                int n = yellow/i;
                int m = i;

                if(n<m)
                    continue;


                int total = (n+2)*2 +m*2;
                System.out.println("n= " + n+ " m= " + m+" total= "+total);
                if (total == brown) {
                    answer[0] = n+2;
                    answer[1] = m+2;
                    return answer;
                }

            }


            return answer;
        }
    }

    public static void main (String[] args){
        Solution sol = new Solution();
        int brown1 = 10;
        int yellow1 = 2;

        int brown2 = 8;
        int yellow2 = 1;

        int brown3 = 24;
        int yellow3 = 24;

        System.out.println(Arrays.toString(sol.solution(brown1,yellow1)));
        System.out.println(Arrays.toString(sol.solution(brown2,yellow2)));
        System.out.println(Arrays.toString(sol.solution(brown3,yellow3)));

    }
}

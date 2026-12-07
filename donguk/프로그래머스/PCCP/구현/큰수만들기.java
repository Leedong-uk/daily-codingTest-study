package donguk.프로그래머스.PCCP.구현;

import java.util.ArrayDeque;
import java.util.ArrayList;

public class 큰수만들기 {
    static class Solution{
        public String solution(String number, int k){
            String answer = "";
            ArrayDeque<Integer> stack = new ArrayDeque<>();
            StringBuilder sb = new StringBuilder();
            int idx = 0;

            while(idx!= number.length()){
                int x = number.charAt(idx) -'0';

                if (stack.isEmpty()) {
                    stack.push(x);
                    idx++;
                    continue;
                }

                while(!stack.isEmpty() && k !=0 && stack.peek()< x){
                    stack.pop();
                    k--;
                }
                stack.push(x);
                idx++;
            }


            for(int x :stack){
                sb.append(x);
            }

            return sb.reverse().toString();
        }

    }

    public static void main(String[] args){
        Solution sol = new Solution();

        String number1 = "1924";
        int k1 = 2;
        String number2 = "1231234";
        int k2 = 3;
        String number3 = "4177252841";
        int k3 = 4;

        System.out.println(sol.solution(number1, k1));
        System.out.println(sol.solution(number2, k2));
        System.out.println(sol.solution(number3, k3));
    }
}

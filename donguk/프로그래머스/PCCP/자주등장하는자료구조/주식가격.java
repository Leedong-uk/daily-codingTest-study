package donguk.프로그래머스.PCCP.자주등장하는자료구조;

import java.util.ArrayDeque;
import java.util.Arrays;

public class 주식가격 {
    static class Solution{
        public int[] solution(int[] prices){
            int[] answer = new int[prices.length];
            ArrayDeque<Integer> stack = new ArrayDeque<>();

            for(int i = 0 ; i < prices.length; i++){
                if (stack.isEmpty()) {
                    stack.push(i);
                }else{
                    while(prices[stack.peek()] > prices[i]){
                        int stackTop = stack.pop();
                        answer[stackTop] = i-stackTop;
                    }

                    stack.push(i);
                }
            }

            while(!stack.isEmpty()){
                int tmp = stack.pop();
                answer[tmp] = prices.length-1 -tmp;
            }

            return answer;
        }
    }

    public static void main(String[] args){
        Solution sol = new Solution();
        int[] prices = {1, 2, 3, 2, 4};
        System.out.println(Arrays.toString(sol.solution(prices)));
    }
}

package donguk.프로그래머스.PCCP.완전탐색;

public class 수식최대화 {
    static class Solution{
        public long solution(String expression){
            long answer = 0;
            return answer;
        }
    }

    public static void main(String[] args){
        Solution sol = new Solution();

        String expression1 = "100-200*300-500+20";
        String expression2 = "50*6-3*2";

        System.out.println(sol.solution(expression1));
        System.out.println(sol.solution(expression2));
    }
}

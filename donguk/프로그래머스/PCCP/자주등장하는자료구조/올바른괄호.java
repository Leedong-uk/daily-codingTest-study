package donguk.프로그래머스.PCCP.자주등장하는자료구조;

import java.util.ArrayDeque;

public class 올바른괄호 {
    static class Solution{
        boolean solution (String s){
            boolean answer = true;
            ArrayDeque<Character> stack = new ArrayDeque<>();

            for(int i = 0; i<s.length(); i++){
                char ch = s.charAt(i);
                if(stack.isEmpty() || ch =='('){
                    stack.offer(ch);
                    continue;
                }


                if (stack.peek() == ')') {
                    stack.offer(ch);
                }else{
                    stack.pollLast();
                }
            }

            if(!stack.isEmpty())
                return false;
            return answer;
        }
    }

    public static void main(String[] args){
        Solution sol = new Solution();

        String s1 = "()()";
        String s2 = "(())()";
        String s3 = ")()(";
        String s4 = "(()(";

        System.out.println(sol.solution(s1));
        System.out.println(sol.solution(s2));
        System.out.println(sol.solution(s3));
        System.out.println(sol.solution(s4));

    }
}

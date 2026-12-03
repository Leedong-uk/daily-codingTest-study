package donguk.프로그래머스.PCCP.자주등장하는자료구조;

import java.util.ArrayDeque;

public class 괄호회전하기 {
    static class Solution{
        public int solution(String s){
            int answer = 0;
            for(int i = 0 ; i<s.length();i++){
                StringBuilder sb = new StringBuilder();

                for(int j = 0 ; j<s.length(); j++){
                    int idx = (j+i) % s.length();
                    sb.append(s.charAt(idx));
                }
                boolean result = check(sb.toString());
                if(result)
                    answer++;
            }

            return answer;
        }

        private boolean check(String s){

            ArrayDeque<Character> stack = new ArrayDeque<>();

            for(int i = 0 ; i<s.length(); i++){
                char ch = s.charAt(i);

                if (stack.isEmpty() || ch == '(' || ch == '{' || ch == '[') {
                    stack.push(ch);
                    continue;
                }

                char stackPeek = stack.peek();
                if(stackPeek == ')'|| stackPeek == '}' || stackPeek == ']')
                    stack.push(ch);
                else{
                    if(ch==')' && stackPeek =='(')
                        stack.pop();
                    else if (ch=='}' && stackPeek =='{')
                        stack.pop();
                    else if (ch==']' && stackPeek =='[')
                        stack.pop();
                    else
                        stack.push(ch);
                }
            }

            if(!stack.isEmpty())
                return false;
            return true;
        }
    }

    public static void main(String[] args){
        Solution sol = new Solution();

        String s1 = "[](){}";
        String s2 = "}]()[{";
        String s3 = "[)(]";
        String s4 = "}}}";

//        System.out.println(sol.solution(s1));
        System.out.println(sol.solution(s2));
//        System.out.println(sol.solution(s3));
//        System.out.println(sol.solution(s4));
    }
}

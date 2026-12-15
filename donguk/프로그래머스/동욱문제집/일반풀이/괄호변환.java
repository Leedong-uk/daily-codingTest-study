package donguk.프로그래머스.동욱문제집.일반풀이;

import java.util.ArrayDeque;

public class 괄호변환 {
    static class Solution{
        public String solution(String p){
            return go(p);
        }

        private String go (String input){
            if(input.isEmpty())
                return "";

            int open = 0;
            int close = 0;
            String u = "";
            String v = "";

            for(int i =0 ; i<input.length(); i++) {
                char ch = input.charAt(i);
                if (ch == '(')
                    open++;
                else
                    close++;

                if (open == close) {
                    u = input.substring(0, i + 1);
                    v = input.substring(i + 1);
                    break;
                }
            }

            if(check(u))
                return u+go(v);

            else{
                StringBuilder sb = new StringBuilder();
                sb.append('(').append(go(v)).append(')');

                for(int j=1; j<u.length()-1; j++)
                    sb.append(u.charAt(j) == '(' ? ')':'(');

                return sb.toString();
            }
        }


        private boolean check(String input){
            ArrayDeque<Character> q = new ArrayDeque<>();

            for(int i= 0 ; i<input.length(); i++){
                char ch = input.charAt(i);
                if(q.isEmpty() || ch =='(')
                    q.add(ch);
                else if(ch == ')'){
                    if(q.peek() =='(')
                        q.pop();
                    else
                        q.add(ch);
                }
            }

            return q.isEmpty();
        }
    }

    public static void main(String[] args){
        Solution sol = new Solution();

        String p1 = "(()())()";
        String p2 = "()";
        String p3 = "()(())()";

        System.out.println(sol.solution(p1));
        System.out.println(sol.solution(p2));
        System.out.println(sol.solution(p3));
    }
}

package donguk.프로그래머스.PCCP.구현;

import java.util.ArrayDeque;
import java.util.HashSet;

public class 스킬트리 {
    static class Solution{
        public int solution(String skill, String[] skillTrees){
            int answer = 0;
            ArrayDeque<Character> stack;
            HashSet<Character> set = new HashSet<>();

            for(String skillTree : skillTrees){
                stack = new ArrayDeque<>();
                for(int i = skill.length()-1;i>=0; i--){
                    char ch = skill.charAt(i);
                    stack.push(ch);
                    set.add(ch);
                }

                boolean check = true;

                for(int i = 0 ; i<skillTree.length();i++){
                    char ch = skillTree.charAt(i);

                    if(!set.contains(ch))
                        continue;

                    if(!stack.isEmpty() && stack.peek() != ch){
                        check = false;
                        break;
                    }else if (!stack.isEmpty() && stack.peek() == ch)
                        stack.pop();;
                }

                if(check){
                    answer++;
                }


            }

            return answer;
        }
    }

    public static void main (String[] args){
        Solution sol = new Solution();

        String skill = "CBD";
        String[] skillTrees = {"BACDE", "CBADF", "AECB", "BDA"};

        System.out.println(sol.solution(skill,skillTrees));
    }
}

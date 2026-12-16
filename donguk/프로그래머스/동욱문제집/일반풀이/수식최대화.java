
package donguk.프로그래머스.동욱문제집.일반풀이;

import java.util.ArrayList;
import java.util.HashSet;

public class 수식최대화 {
    static class Solution{
        static ArrayList<int[]> priority;
        static long answer;

        public long solution(String expression) {
            answer = Long.MIN_VALUE;

            HashSet<Character> set = new HashSet<>();
            ArrayList<Character> operationList = new ArrayList<>();
            ArrayList<Character> operations = new ArrayList<>();
            ArrayList<Long> numbers = new ArrayList<>();
            StringBuilder sb = new StringBuilder();
            priority = new ArrayList<>();

            for(int i=0; i<expression.length(); i++){
                char ch = expression.charAt(i);
                if(ch=='-' || ch =='*' || ch =='+'){
                    set.add(ch);
                    operations.add(ch);
                    numbers.add(Long.parseLong(sb.toString()));
                    sb = new StringBuilder();
                    continue;
                }
                sb.append(ch);
            }

            for(Character c:set)
                operationList.add(c);

            numbers.add(Long.parseLong(sb.toString()));
            perm(0,set.size(),new int[set.size()],new boolean[set.size()]);

            for(int[] p : priority){
                ArrayList<Character> copyOperations = new ArrayList<>(operations);
                ArrayList<Long> copyNumbers = new ArrayList<>(numbers);

                for(int index : p){
                    char currentOperation = operationList.get(index);

                    while(copyOperations.indexOf(currentOperation) != -1){
                        int idx = copyOperations.indexOf(currentOperation);
                        long tmp;

                        if(currentOperation == '+'){
                            tmp = copyNumbers.get(idx) + copyNumbers.get(idx+1);
                        }else if(currentOperation == '-'){
                            tmp = copyNumbers.get(idx) - copyNumbers.get(idx+1);
                        }else{
                            tmp = copyNumbers.get(idx) * copyNumbers.get(idx+1);
                        }

                        copyOperations.remove(idx);
                        copyNumbers.remove(idx);
                        copyNumbers.remove(idx);
                        copyNumbers.add(idx,tmp);
                    }
                }

                answer = Math.max(answer, Math.abs(copyNumbers.get(0)));
            }

            return answer;
        }

        private void perm (int cnt, int n , int[] tmp, boolean[] visited){
            if(cnt == n){
                int[] clone = tmp.clone();
                priority.add(clone);
                return;
            }

            for(int i=0; i<n; i++){
                if(visited[i])
                    continue;
                visited[i] = true;
                tmp[cnt] = i;
                perm(cnt+1,n,tmp,visited);
                visited[i] = false;
            }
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

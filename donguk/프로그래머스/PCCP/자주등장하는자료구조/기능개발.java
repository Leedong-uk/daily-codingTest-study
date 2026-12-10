package donguk.프로그래머스.PCCP.자주등장하는자료구조;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;

public class 기능개발 {
    static class Solution{
        public int[] solution(int[] progresses,int[] speeds){
            int[] answer;
            ArrayDeque<Integer> stack = new ArrayDeque<>();
            ArrayList<Integer> result = new ArrayList<>();

            for(int i = progresses.length-1 ; i >= 0;i--){
                int tmp = 100-progresses[i];
                if(tmp%speeds[i] ==0 ){
                    stack.push(tmp/speeds[i]);
                }else{
                    stack.push(tmp/speeds[i] + 1);
                }
            }

            while (!stack.isEmpty()) {
                int cnt = 1;
                int curr = stack.pop();

                while(!stack.isEmpty() && curr>=stack.peek()){
                    cnt++;
                    stack.pop();
                }

                result.add(cnt);
            }

            answer = new int[result.size()];
            for(int i = 0 ; i<answer.length; i++){
                answer[i] = result.get(i);
            }


            return answer;
        }
    }

    public static void main(String[] args){
        Solution sol = new Solution();
        int[] progresses1 = {93, 30, 55};
        int[] speeds1 = {1, 30, 5};

        int[] progresses2 = {95, 90, 99, 99, 80, 99};
        int[] speeds2 = {1, 1, 1, 1, 1, 1};

        System.out.println(Arrays.toString(sol.solution(progresses1,speeds1)));
        System.out.println(Arrays.toString(sol.solution(progresses2,speeds2)));
    }
}

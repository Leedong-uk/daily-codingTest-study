package donguk.프로그래머스.PCCP.자주등장하는자료구조;

import java.util.Arrays;
import java.util.PriorityQueue;

public class 이중우선순위큐 {
    static class Solution{
        public int[] solution(String[] operations){

            PriorityQueue<Integer> minQ = new PriorityQueue<>();
            PriorityQueue<Integer> maxQ = new PriorityQueue<>((a,b)->b-a);

            for(String s: operations){
                String[] tmp = s.split(" ");
                String operation = tmp[0];
                int number =Integer.parseInt(tmp[1]);

                if (operation.equals("I")) {
                    minQ.add(number);
                    maxQ.add(number);
                }else if (operation.equals("D")){
                    if(number>0){
                        Integer num = maxQ.poll();
                        minQ.remove(num);
                    }else{
                        Integer num = minQ.poll();
                        maxQ.remove(num);
                    }
                }
            }


            if(!minQ.isEmpty()){
                return new int[]{maxQ.poll(),minQ.poll()};
            }
            return new int[] {0,0};
        }
    }


    public static void main(String[] args) {
        Solution sol = new Solution();

        String[] operations1 = {"I 16", "I -5643", "D -1", "D 1", "D 1", "I 123", "D -1"};
        String[] operations2 = {"I -45", "I 653", "D 1", "I -642", "I 45", "I 97", "D 1", "D -1", "I 333"};

        System.out.println(Arrays.toString(sol.solution(operations1)));
        System.out.println(Arrays.toString(sol.solution(operations2)));

    }
}

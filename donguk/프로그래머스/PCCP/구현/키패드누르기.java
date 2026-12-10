package donguk.프로그래머스.PCCP.구현;

import java.util.HashMap;

public class 키패드누르기 {
    static class Solution{
        public String solution(int[] numbers,String hand){
            HashMap<Integer,Character> dic = new HashMap<>();
            HashMap<Integer,int[]> location = new HashMap<>();
            StringBuilder sb = new StringBuilder();


            for(int i = 1; i<10; i++){
                if(i%3 == 0){
                    dic.putIfAbsent(i,'R');
                }else if((i-1)%3 == 0){
                    dic.putIfAbsent(i,'L');
                }else
                    dic.putIfAbsent(i,'?');
            }
            dic.putIfAbsent(0,'?');

            for(int i = 1; i < 10; i++){
                location.put(i, new int[]{(i-1)/3, (i-1)%3});
            }
            location.put(0, new int[]{3,1});

            int[] left = {3,0};
            int[] right = {3,2};

            for(int i : numbers){
                if(dic.get(i)!='?'){
                    if(dic.get(i) == 'R'){
                        right = location.get(i);
                        sb.append('R');
                    }else{
                        left = location.get(i);
                        sb.append('L');
                    }
                }else{
                    int[] target = location.get(i);
                    int leftDistance = Math.abs(left[0]-target[0]) + Math.abs(left[1]-target[1]);
                    int rightDistance = Math.abs(right[0]-target[0]) + Math.abs(right[1]-target[1]);

                    if(leftDistance<rightDistance){
                        left = target;
                        sb.append('L');
                    }else if (rightDistance<leftDistance){
                        right = target;
                        sb.append('R');
                    }else{
                        if(hand.equals("right")){
                            right = target;
                            sb.append('R');
                        }else{
                            left = target;
                            sb.append('L');
                        }
                    }

                }

            }

            return sb.toString();
        }
    }

    public static void main(String[] args){
        Solution sol = new Solution();

        int[] numbers1 = {1, 3, 4, 5, 8, 2, 1, 4, 5, 9, 5};
        String hand1 = "right";

        int[] numbers2 = {7, 0, 8, 2, 8, 3, 1, 5, 7, 6, 2};
        String hand2 = "left";

        int[] numbers3 = {1, 2, 3, 4, 5, 6, 7, 8, 9, 0};
        String hand3 = "right";

        System.out.println(sol.solution(numbers1,hand1));
        System.out.println(sol.solution(numbers2,hand2));
        System.out.println(sol.solution(numbers3,hand3));
    }
}

package donguk.프로그래머스.PCCP.자주등장하는자료구조;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;

public class 보석쇼핑 {
    static class Solution{
        public int[] solution(String[] gems){
            int[] answer = new int[2];
            HashMap<String,Integer> dic = new HashMap<>();
            HashMap<String,Integer> cur = new HashMap<>();

            for(String gem : gems){
                dic.putIfAbsent(gem,0);
                dic.put(gem,dic.get(gem)+1);
            }

            int left = 0;
            int right = 0;
            int minLength = Integer.MAX_VALUE;

            while(true){

//                오른쪽 이동
                while(right<gems.length && cur.size() < dic.size()){
                    cur.putIfAbsent(gems[right],0);
                    cur.put(gems[right],cur.get(gems[right])+1);
                    right++;
                }

                if(cur.size() < dic.size())
                    break;

                if(right - left<minLength){
                    minLength = right -left;
                    answer[0] = left;
                    answer[1] = right;
                }


               while(left<right){
                   String gem = gems[left];
                   int count = cur.get(gem);

                   if(count == 1){
                       cur.remove(gem);
                       left++;
                       break;
                   }else{
                       cur.put(gem,count -1);
                       left++;
                   }
               }

                if(right - left<minLength){
                    minLength = right -left;
                    answer[0] = left;
                    answer[1] = right;
                }

                // 오른쪽도 끝이고 더 이상 유효한 구간을 만들 수 없으면 종료
                if (right == gems.length) {
                    break;
                }

            }


            return answer;
        }
    }

    public static void main(String[] args){
        Solution sol = new Solution();

        String[] gems1= {"DIA", "RUBY", "RUBY", "DIA", "DIA", "EMERALD", "SAPPHIRE", "DIA"};
        String[] gems2= {"AA", "AB", "AC", "AA", "AC"};
        String[] gems3= {"XYZ", "XYZ", "XYZ"};
        String[] gems4= {"ZZZ", "YYY", "NNNN", "YYY", "BBB"};

        System.out.println(Arrays.toString(sol.solution(gems1)));
        System.out.println(Arrays.toString(sol.solution(gems2)));
        System.out.println(Arrays.toString(sol.solution(gems3)));
        System.out.println(Arrays.toString(sol.solution(gems4)));
    }
}

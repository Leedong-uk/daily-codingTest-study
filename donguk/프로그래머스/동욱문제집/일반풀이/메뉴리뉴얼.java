package donguk.프로그래머스.동욱문제집.일반풀이;

import java.util.Arrays;
import java.util.HashMap;

public class 메뉴리뉴얼 {
    static class Solution{
        HashMap<Integer,HashMap<String,Integer>> dic;
        public String[] solution(String[] orders,int[] course){
            String[] answer = {};
            dic = new HashMap<>();

            for(String order : orders){
                for(int r: course){
                    comb(0,0,r,order,new StringBuilder());
                }
            }



            return answer;
        }

        private void comb (int start , int cnt , int r , String order , StringBuilder sb ){
            if(cnt == r){
                String str = sb.toString();
                int key = sb.length();

                dic.putIfAbsent(key,new HashMap<>());

                HashMap<String,Integer> map = dic.get(key);
                map.putIfAbsent(str,0);
                map.put(str,map.get(str)+1);
                return;
            }

            for(int i=start; i<order.length(); i++){
                sb.append(order.charAt(i));
                comb(i+1,cnt+1,r,order,sb);
                sb.deleteCharAt(sb.length()-1);
            }
        }
    }
    public static void main(String[] args){
        Solution sol = new Solution();

        String[] orders1 = {"ABCFG", "AC", "CDE", "ACDE", "BCFG", "ACDEH"};
        int[] course1 = {2,3,4};

        String[] orders2 = {"ABCDE", "AB", "CD", "ADE", "XYZ", "XYZ", "ACD"};
        int[] course2 = {2,3,5};

        String[] orders3= {"XYZ", "XWY", "WXA"};
        int[] course3 = {2,3,4};

        System.out.println(Arrays.toString(sol.solution(orders1,course1)));
//        System.out.println(Arrays.toString(sol.solution(orders2,course2)));
//        System.out.println(Arrays.toString(sol.solution(orders3,course3)));
    }
}

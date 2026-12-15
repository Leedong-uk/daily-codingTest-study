package donguk.프로그래머스.동욱문제집.일반풀이;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;

public class 메뉴리뉴얼 {
    static class Solution{
        int maxCnt;
        HashMap<String,Integer> dic;
        public String[] solution(String[] orders,int[] course){
            ArrayList<String> result = new ArrayList<>();

            for(int c : course){
                maxCnt = Integer.MIN_VALUE;
                dic = new HashMap<>();
                for(String order : orders){
                    char[] tmp = order.toCharArray();
                    Arrays.sort(tmp);
                    StringBuilder sb =new StringBuilder();

                    for(char t: tmp)
                        sb.append(t);

                    comb(0,0,c,sb.toString(),new StringBuilder());
                }

                for(String key :dic.keySet()){
                    if(dic.get(key) == maxCnt && maxCnt>=2)
                        result.add(key);
                }
            }

            String[] answer = new String[result.size()];
            Collections.sort(result);

            for(int i = 0; i<result.size(); i++){
                answer[i] = result.get(i);
            }


            return answer;
        }

        private void comb (int start , int cnt , int r , String order , StringBuilder sb ){
            if(cnt == r){
                String str = sb.toString();

                dic.putIfAbsent(str,0);
                dic.put(str,dic.get(str)+1);

                int t = dic.get(str);
                maxCnt = Math.max(t,maxCnt);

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
        System.out.println(Arrays.toString(sol.solution(orders2,course2)));
        System.out.println(Arrays.toString(sol.solution(orders3,course3)));
    }
}

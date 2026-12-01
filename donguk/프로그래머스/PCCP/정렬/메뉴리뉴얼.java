package donguk.프로그래머스.PCCP.정렬;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;

public class 메뉴리뉴얼 {
    static class Solution{
        HashMap<String, Integer> dic;
        int result;
        String[] order;

        public String[] solution(String[] orders, int[] course) {
            String[] answer;
            ArrayList<String> tmp = new ArrayList<>();
            order = orders;

            for(int i = 0; i<orders.length;i++){
                char[] arr = orders[i].toCharArray();
                Arrays.sort(arr);
                orders[i] = new String(arr);
            }


            for(int i = 0 ; i<course.length; i++){
                result = 0;
                dic = new HashMap<>();

                for(int j=0;j<order.length;j++){
                    if(order[j].length()<course[i])
                        continue;
                    comb(course[i], 0, 0, new char[course[i]],order[j]);
                }


                for(String key: dic.keySet()){
                    if (dic.get(key) == result && result>=2) {
                        tmp.add(key);
                    }
                }
            }

//            여기
            answer = new String[tmp.size()];

            for(int i = 0 ; i<answer.length;i++){
                answer[i] = tmp.get(i);
            }

            Arrays.sort(answer);

            return answer;
        }

        private void comb(int n, int cnt ,int start, char[] tmp,String order){
            if(cnt == n){
                String s = new String(tmp);
                dic.put(s, dic.getOrDefault(s,0)+1);

                int currentCnt = dic.get(s);

                if(currentCnt > result){
                    result = currentCnt;
                }
                return;
            }

            for (int j = start; j < order.length(); j++) {
                tmp[cnt] = order.charAt(j);
                comb(n, cnt + 1, j + 1, tmp, order);
            }

        }
    }


    public static void main(String[] args) {
        Solution sol = new Solution();

        String[] orders1 = {"ABCFG", "AC", "CDE", "ACDE", "BCFG", "ACDEH"};
        int[] course1 = {2,3,4};
        String[] orders2 = {"ABCDE", "AB", "CD", "ADE", "XYZ", "XYZ", "ACD"};
        int[] course2 = {2,3,5};
        String[] orders3 = {"XYZ", "XWY", "WXA"};
        int[] course3 = {2,3,4};

//        System.out.println(Arrays.toString(sol.solution(orders1, course1)));
        System.out.println(Arrays.toString(sol.solution(orders2, course2)));
//        System.out.println(Arrays.toString(sol.solution(orders3, course3)));
    }


}

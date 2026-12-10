package donguk.프로그래머스.PCCP.이진탐색;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;

public class 순위검색 {
    static class Solution{
        HashMap<String, ArrayList<Integer>> dic;
        public int[] solution(String[] info, String[] query) {
            int[] answer = new int[query.length];
            dic = new HashMap<>();

            for(String s : info){
                String[] arr = s.split(" ");
                generate(arr, 0, "");
            }

            for(String key : dic.keySet())
                Collections.sort(dic.get(key));


            for(int i = 0 ; i<query.length;i++){
                String[] tmp = query[i].split(" ");
                int score = Integer.parseInt(tmp[tmp.length - 1]);

                StringBuilder sb = new StringBuilder();
                for (int j =0; j<tmp.length-1;j++){
                    if(!tmp[j].equals("and"))
                        sb.append(tmp[j]);
                }

                String key = sb.toString();

                if (!dic.containsKey(key)) {
                    answer[i] = 0;
                    continue;
                }


                int left = 0;
                int right = dic.get(key).size();

                while(left<right){
                    int mid = (left+right)/2;
                    int value = dic.get(key).get(mid);

                    if(value>=score)
                        right = mid;
                    else
                        left = mid+1;
                }
                answer[i] = dic.get(key).size()-left;

            }

            return answer;
        }

        private void generate(String[] arr, int cnt , String tmp){
            if(cnt == 4){
                dic.putIfAbsent(tmp, new ArrayList<>());
                dic.get(tmp).add(Integer.parseInt(arr[cnt]));
                return;
            }

            String tmp1 = tmp+arr[cnt];
            String tmp2 = tmp+"-";

            generate(arr, cnt + 1, tmp1);
            generate(arr, cnt + 1, tmp2);


        }
    }

    public static void main(String[] args) {
        Solution sol = new Solution();

//        10^4
        String[] info = {
                "java backend junior pizza 150",
                "python frontend senior chicken 210",
                "python frontend senior chicken 150",
                "cpp backend senior pizza 260",
                "java backend junior chicken 80",
                "python backend senior chicken 50"
        };
//        10^5
        String[] query = {
                "java and backend and junior and pizza 100",
                "python and frontend and senior and chicken 200",
                "cpp and - and senior and pizza 250",
                "- and backend and senior and - 150",
                "- and - and - and chicken 100",
                "- and - and - and - 150"
        };

        System.out.println(Arrays.toString(sol.solution(info, query)));
    }

}

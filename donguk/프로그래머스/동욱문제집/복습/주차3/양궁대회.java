package donguk.프로그래머스.동욱문제집.복습.주차3;

import java.util.ArrayList;
import java.util.Arrays;

public class 양궁대회 {
    static class Solution{
        int[] info;
        ArrayList<Integer> result;
        public int[] solution(int n, int[] inf){
            int[] answer = {};
            info = inf;
            result = new ArrayList<>();

            return answer;
        }
        private void go (int cnt , int n, ArrayList<Integer> record){
            if(n==0){
                int lionScore = 0;
                int peachScore = 0;
                ArrayList<Integer>tmp = new ArrayList<>(record);
                if(cnt !=info.length ){
                    for(int i=0; i<info.length-cnt; i++)
                        tmp.add(0);
                }

                for(int i=0; i<info.length;i++){
                    int lionArrow = record.get(i);
                    int peachArrow = info[i];

                    if(lionArrow>peachArrow)
                        lionScore+=info.length-i-1;
                    else
                        peachScore +=info.length-i-1;
                }

                if(lionScore>peachScore){
                    for(int i=0; i<info.length;i++){
                        int t = tmp.get(i);
                        int r = result.get(i);
                        if(t<r){
                            result = tmp;
                            break;
                        }
                    }
                }else{
                    return;
                }

            }
        }
    }
    public static void main(String[] args){
        Solution sol = new Solution();

        int n1= 5;
        int[] info1 = {2,1,1,1,0,0,0,0,0,0,0};

        int n2 = 1;
        int[] info2 = {1,0,0,0,0,0,0,0,0,0,0};

        int n3 = 9;
        int[] info3 = {0,0,1,2,0,1,1,1,1,1,1};

        int n4 = 10;
        int[] info4 = {0,0,0,0,0,0,0,0,3,4,3};

        System.out.println(Arrays.toString(sol.solution(n1, info1)));
        System.out.println(Arrays.toString(sol.solution(n2, info2)));
        System.out.println(Arrays.toString(sol.solution(n3, info3)));
        System.out.println(Arrays.toString(sol.solution(n4, info4)));

    }
}

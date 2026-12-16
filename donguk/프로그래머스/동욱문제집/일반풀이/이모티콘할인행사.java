package donguk.프로그래머스.동욱문제집.일반풀이;

import java.util.ArrayList;
import java.util.Arrays;

public class 이모티콘할인행사 {
    static class Solution{
        ArrayList<int[]> record;
        ArrayList<int[]> result;
        int[] rate;
        public int[] solution(int[][] users, int[] emoticons){
            record = new ArrayList<>();
            result = new ArrayList<>();
            rate = new int[] {10,20,30,40};
            perm(0,emoticons.length,new int[emoticons.length]);

            for(int[] rate : record)
                result.add(go(users, rate, emoticons));

            result.sort((a,b)->{
                if(a[0] == b[0])
                    return b[1]-a[1];
                return b[0]-a[0];
            });

            return result.get(0);
        }

        private int[] go(int[][] users, int[] rate, int[] emoticons){
            int userTotal = 0;
            int emoticonPlusCnt = 0;

            for(int[] user : users){
                int userRate = user[0];
                int userPrice = user[1];
                int tmp = 0;
                boolean flag = false;

                for(int i= 0 ; i<rate.length; i++){
                    int emoticonPrice = emoticons[i] - ( emoticons[i] * rate[i]/100 );

                    if(rate[i]>= userRate)
                        tmp+= emoticonPrice;

                    if(tmp>=userPrice){
                        flag = true;
                        break;
                    }
                }

                if(flag){
                    emoticonPlusCnt++;
                }else{
                    userTotal += tmp;
                }

            }

            return new int[] {emoticonPlusCnt,userTotal};
        }

        private void perm(int cnt ,int r, int[] tmp){
            if(cnt == r){
                int[] clone = tmp.clone();
                record.add(clone);
                return;
            }

            for(int i=0; i<4; i++){
                tmp[cnt] = rate[i];
                perm(cnt+1,r,tmp);
            }
        }
    }

    public static void main(String[] args){
        Solution sol = new Solution();

        int[][] users1 = {{40, 10000}, {25, 10000}};
        int[] emoticons1 = 	{7000, 9000};

        int[][] users2 = {{40, 2900}, {23, 10000}, {11, 5200}, {5, 5900}, {40, 3100}, {27, 9200}, {32, 6900}};
        int[] emoticons2 = {1300, 1500, 1600, 4900};

        System.out.println(Arrays.toString(sol.solution(users1, emoticons1)));
        System.out.println(Arrays.toString(sol.solution(users2, emoticons2)));

    }
}

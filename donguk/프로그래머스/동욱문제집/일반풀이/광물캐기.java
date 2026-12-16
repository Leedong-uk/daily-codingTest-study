package donguk.프로그래머스.동욱문제집.일반풀이;


public class 광물캐기 {
    static class Solution{
        int minFatigue;

        public int solution(int[] picks, String[] minerals){
            minFatigue = Integer.MAX_VALUE;
            go(0,picks[0],picks[1],picks[2],0,minerals);
            return minFatigue;
        }

        public void go(int startIdx, int diamondCnt, int ironCnt, int stoneCnt, int fatigue,String[] minerals){
            if(diamondCnt+ironCnt+stoneCnt == 0){
                minFatigue = Math.min(minFatigue,fatigue);
                return;
            }


            int endIdx = startIdx+5-1;
            if(endIdx>=minerals.length)
                endIdx = minerals.length-1;

            int diaFatigue = 0;
            int ironFatigue = 0;
            int stoneFatigue = 0;

            for(int i= startIdx; i<=endIdx; i++){
                String mine = minerals[i];
                if(mine.equals("diamond")){
                    diaFatigue+=1;
                    ironFatigue+=5;
                    stoneFatigue+=25;
                }else if(mine.equals("iron")){
                    diaFatigue+=1;
                    ironFatigue+=1;
                    stoneFatigue+=5;
                }else{
                    diaFatigue+=1;
                    ironFatigue+=1;
                    stoneFatigue+=1;
                }
            }

            if(diamondCnt>=1)
                go(startIdx+5,diamondCnt-1,ironCnt,stoneCnt,fatigue+diaFatigue,minerals);

            if(ironCnt >=1)
                go(startIdx+5,diamondCnt,ironCnt-1,stoneCnt,fatigue+ironFatigue,minerals);

            if(stoneCnt>=1)
                go(startIdx+5,diamondCnt,ironCnt,stoneCnt-1,fatigue+stoneFatigue,minerals);

        }


    }



    public static void main(String[] args){
        Solution sol = new Solution();

        int[] picks1 ={1, 3, 2};
        String[] minerals1 = {"diamond", "diamond", "diamond", "iron", "iron", "diamond", "iron", "stone"};

        int[] picks2 ={0, 1, 1};
        String[] minerals2 = {"diamond", "diamond", "diamond", "diamond", "diamond"
                , "iron", "iron", "iron", "iron", "iron"
                , "diamond"};

        System.out.println(sol.solution(picks1, minerals1));
        System.out.println(sol.solution(picks2, minerals2));
    }
}

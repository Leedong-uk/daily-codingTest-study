package donguk.프로그래머스.동욱문제집.일반풀이;

import java.util.ArrayList;
import java.util.Arrays;

public class 양궁대회 {
    static int maxDiff;
    static ArrayList<Integer> tmp;
    static class Solution{
        ArrayList<int[]> result;
        public int[] solution (int n , int[] info){
            int[] answer = new int[11];
            result = new ArrayList<>();
            maxDiff = Integer.MIN_VALUE;
            tmp = new ArrayList<>();

            go(n,10, new ArrayList<>(), info);

            if(tmp.isEmpty())
                return new int[] {-1};

            for(int i=0; i<11; i++){
                answer[i] = tmp.get(i);
            }
            return answer;
        }

        private void go (int n , int score, ArrayList<Integer> lionList,int[] info){
//            종료조건
//            남은 화살 처리 필요 + 라이언 승리 조건
            if(score == 0){
                lionList.add(n);

                int appeachTotalScore= 0;
                int lionTotalScore =0;

                for(int i =0; i<11; i++){
                    int point = 10-i;
                    int appeachArrow = info[i];
                    int lionArrow = lionList.get(i);

                    if(appeachArrow == 0 && lionArrow == 0)
                        continue;

                    if(appeachArrow>= lionArrow)
                        appeachTotalScore += point;
                    else
                        lionTotalScore += point;
                }

                int diff = lionTotalScore - appeachTotalScore;

                if(diff<=0){
                    lionList.remove(lionList.size()-1);
                    return;
                }

                if(diff>maxDiff){
                    maxDiff = diff;
                    tmp = new ArrayList<>(lionList);
                }else if(diff == maxDiff){
                    for(int i = 10; i >= 0; i--){
                        if(lionList.get(i) > tmp.get(i)){
                            tmp = new ArrayList<>(lionList);
                            break;
                        }else if(lionList.get(i) < tmp.get(i)){
                            break;
                        }
                    }
                }

                lionList.remove(lionList.size()-1);
                return;
            }

//            재귀
            int appeachIdx = 10-score;
            int appeachArrow = info[appeachIdx];

            if(n> appeachArrow){
//                라이언 승리
                lionList.add(appeachArrow + 1);
                go(n-(appeachArrow+1), score-1, lionList,info);
                lionList.remove(lionList.size()-1);
//                어피치 승리

                lionList.add(0);
                go(n,score-1,lionList,info);
                lionList.remove(lionList.size()-1);

            }else{
//                어피치 승리
                lionList.add(0);
                go(n,score-1,lionList,info);
                lionList.remove(lionList.size()-1);
            }

        }
    }

    public static void main(String[] args) {
        Solution sol = new Solution();

        int n1 = 5;
        int n2 = 1;
        int n3 = 9;
        int n4 = 10;

        int[] info1 = {2,1,1,1,0,0,0,0,0,0,0};
        int[] info2 = {1,0,0,0,0,0,0,0,0,0,0};
        int[] info3 = {0,0,1,2,0,1,1,1,1,1,1};
        int[] info4 = {0,0,0,0,0,0,0,0,3,4,3};

        System.out.println(Arrays.toString(sol.solution(n1, info1)));
        System.out.println(Arrays.toString(sol.solution(n2, info2)));
        System.out.println(Arrays.toString(sol.solution(n3, info3)));
        System.out.println(Arrays.toString(sol.solution(n4, info4)));

    }
}

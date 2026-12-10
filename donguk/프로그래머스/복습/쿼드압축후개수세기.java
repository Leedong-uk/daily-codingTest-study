package donguk.프로그래머스.복습;

import java.util.Arrays;

public class 쿼드압축후개수세기 {
    static int[][] map;
    static int zeroCnt;
    static int oneCnt;
    static class Solution{
        public int[] solution(int[][] arr){
            int[] answer = new int[2];
            map = arr;
            zeroCnt=0;
            oneCnt=0;
            dfs(0,0,arr.length);
            answer[0] = zeroCnt;
            answer[1] = oneCnt;
            return answer;
        }


        private int dfs(int offSetX , int offSetY, int width){
            if(width == 1){
                if(map[offSetX][offSetY]==0)
                    zeroCnt++;
                else
                    oneCnt++;
                return map[offSetX][offSetY];
            }

            int half = width / 2;
            int sum =dfs(offSetX,offSetY,half)
                    +dfs(offSetX,offSetY+half,half)
                    +dfs(offSetX+half,offSetY,half)
                    +dfs(offSetX+half,offSetY+half,half);

            if(sum == 0){
                zeroCnt -=3;
            }else if (sum == width*width){
                oneCnt -=3;
            }

            return sum;
        }
    }



    public static void main(String[] args){
        Solution sol = new Solution();

        int[][] arr1={{1,1,0,0},
                {1,0,0,0},
                {1,0,0,1},
                {1,1,1,1}};

        int[][] arr2={{1,1,1,1,1,1,1,1},
                {0,1,1,1,1,1,1,1},
                {0,0,0,0,1,1,1,1},
                {0,1,0,0,1,1,1,1},
                {0,0,0,0,0,0,1,1},
                {0,0,0,0,0,0,0,1},
                {0,0,0,0,1,0,0,1},
                {0,0,0,0,1,1,1,1}};

        System.out.println(Arrays.toString(sol.solution(arr1)));
        System.out.println(Arrays.toString(sol.solution(arr2)));
    }
}

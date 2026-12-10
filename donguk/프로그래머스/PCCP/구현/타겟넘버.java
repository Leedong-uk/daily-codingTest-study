package donguk.프로그래머스.PCCP.구현;

public class 타겟넘버 {
    static class Solution{
        static int answer;
        static int[] number;
        public int solution(int[] numbers, int target){
             answer= 0;
             number =numbers;
             dfs(0,0,target);
            return answer;
        }

        private void dfs(int cnt,int tmp, int target){
            if(cnt == number.length){
                if(tmp == target)
                    answer++;
                return;
            }

            dfs(cnt+1,tmp+number[cnt],target);
            dfs(cnt+1,tmp-number[cnt],target);
        }
    }

    public static void main(String[] args){
        Solution sol = new Solution();

        int[] numbers1 = {1, 1, 1, 1, 1};
        int target1 = 3;

        int[] numbers2 = {4, 1, 2, 1};
        int target2 = 4;

        System.out.println(sol.solution(numbers1,target1));
        System.out.println(sol.solution(numbers2,target2));
    }
}

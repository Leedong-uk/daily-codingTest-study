package donguk.프로그래머스.동욱문제집.일반풀이;

public class 타겟넘버 {
    static class Solution{
        static int answer;
        public int solution(int[] numbers, int target){
            answer = 0;
            go(0,0,numbers,target);

            return answer;
        }

        private void go(int cnt, int tmp,int[] numbers, int target){
            if(cnt == numbers.length){
                if(tmp == target)
                    answer++;
                return;
            }

            go(cnt+1,tmp+numbers[cnt],numbers,target);
            go(cnt+1,tmp-numbers[cnt],numbers,target);

        }

    }

    public static void main(String[] args){
        Solution sol = new Solution();

        int[] numbers1 = {1,1,1,1,1};
        int target1 = 3;

        int[] numbers2 = {4,1,2,1};
        int target2 = 4;

        System.out.println(sol.solution(numbers1,target1));
        System.out.println(sol.solution(numbers2,target2));

    }
}

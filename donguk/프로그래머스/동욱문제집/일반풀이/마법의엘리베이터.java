package donguk.프로그래머스.동욱문제집.일반풀이;

public class 마법의엘리베이터 {
    static class Solution{
        int answer;
        public int solution(int storey){
            answer = Integer.MAX_VALUE;

            int tmp = storey;
            int cnt = 0;

            while(tmp!=0){
                tmp = tmp/10;
                cnt++;
            }
            go(0,storey,0,cnt);

            return answer;
        }


        private void go(int cnt, int current,int step, int target){
            if(cnt == target){
                int modular = (int) Math.pow(10,cnt);
                step += current / modular;
                answer = Math.min(answer,step);
                return;
            }


            int tmp = current;
            if(cnt == 0){
                int curNum = tmp%10;

                if(curNum== 0){
                    go(cnt+1,current,step,target);
                }else{
                    int need = 10- curNum;
                    go(cnt+1,current-curNum,step+curNum,target);
                    go (cnt+1,current+need,step+need,target);
                }
                return;
            }


            int modular = (int) Math.pow(10,cnt);
            int curNum = tmp/modular%10;

            if(curNum ==0){
                go(cnt+1,current,step,target);
            }else{
                int need = 10- curNum;
                go(cnt+1,current- (curNum*modular),step+curNum,target);
                go(cnt+1,current+ (need*modular),step+need,target);
            }
        }
    }

    public static void main(String[] args){
        Solution sol = new Solution();

        int storey1 = 16;
        int storey2 = 2554;

//        System.out.println(sol.solution(storey1));
        System.out.println(sol.solution(storey2));
    }
}

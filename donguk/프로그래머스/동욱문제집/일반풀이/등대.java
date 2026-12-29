package donguk.프로그래머스.동욱문제집.일반풀이;

public class 등대 {
    static class Solution{
        public int solution(int n, int[][] lightHouse){
            int answer = 0;
            return answer;
        }
    }

    public static void main(String[] args){
        Solution sol = new Solution();

        int n1 = 8;
        int[][] lightHouse1 = {{1, 2}, {1, 3}, {1, 4}, {1, 5}, {5, 6}, {5, 7}, {5, 8}};

        int n2 = 10;
        int[][] lightHouse2 = {{4, 1}, {5, 1}, {5, 6}, {7, 6}, {1, 2}, {1, 3}, {6, 8}, {2, 9}, {9, 10}};

        System.out.println(sol.solution(n1, lightHouse1));
        System.out.println(sol.solution(n2, lightHouse2));

    }
}

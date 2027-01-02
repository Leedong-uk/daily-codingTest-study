package donguk.프로그래머스.동욱문제집.복습.주차3;

public class 미로탈출명령어 {
    static class Solution {
        public String solution(int n, int m, int x, int y, int r, int c, int k) {
            String answer = "";

            Point current = new Point(x - 1, y - 1);
            Point target = new Point(r - 1, c - 1);

            int minDist = Math.abs(current.x - target.x) + Math.abs(current.y - target.y);

            if (k < minDist)
                return "impossible";

            if ((k - minDist) % 2 == 1)
                return "impossible";

            return answer;
        }

        static class Point {
            int x;
            int y;

            Point(int x, int y) {
                this.x = x;
                this.y = y;
            }

            @Override
            public boolean equals(Object o) {
                if (o == null || getClass() != o.getClass())
                    return false;
                Point point = (Point) o;

                return x == point.x && y == point.y;
            }


            public static void main(String[] args) {
                Solution sol = new Solution();

                System.out.println(sol.solution(3, 4, 2, 3, 3, 1, 5));
                System.out.println(sol.solution(2, 2, 1, 1, 2, 2, 2));
                System.out.println(sol.solution(3, 3, 1, 2, 3, 3, 4));

            }
        }
    }
}

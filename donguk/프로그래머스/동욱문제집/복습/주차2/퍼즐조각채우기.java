package donguk.프로그래머스.동욱문제집.복습.주차2;

import java.util.ArrayDeque;
import java.util.ArrayList;

public class 퍼즐조각채우기 {
    static class Solution{
        ArrayList<ArrayList<int[]>> blankGroup;
        ArrayList<ArrayList<int[]>> puzzleGroup;

        int[] dx = {0, 0, 1, -1};
        int[] dy = {1, -1, 0, 0};

        public int solution (int[][] gameBoard, int[][] table){
            int answer = 0;
            blankGroup = new ArrayList<>();
            puzzleGroup = new ArrayList<>();

            findBlank(gameBoard);
            findPuzzle(table);

            normalizeGroup(blankGroup);
            normalizeGroup(puzzleGroup);

            for(ArrayList<int[]> puzzle : puzzleGroup){
                if(find(puzzle))
                    answer+=puzzle.size();
            }
            return answer;
        }

        private boolean find(ArrayList<int[]> puzzle){
            for(ArrayList<int[]> blank : blankGroup){

                if(puzzle.size() != blank.size())
                    continue;

                ArrayList<int[]> rotatePuzzle = puzzle;

                for(int k= 0 ; k<4 ; k++){
                    boolean flag = true;
                    rotatePuzzle = rotate(rotatePuzzle);
                    for(int i = 0 ; i< rotatePuzzle.size();i++){
                        int[] p =rotatePuzzle.get(i);
                        int[] b = blank.get(i);

                        if(p[0] != b[0] || p[1] !=b[1]){
                            flag = false;
                            break;
                        }
                    }

                    if(flag){
                        blankGroup.remove(blank);
                        return true;
                    }

                }
            }
            return false;
        }

        private ArrayList<int[]> rotate(ArrayList<int[]> puzzle){
            ArrayList<int[]> result = new ArrayList<>();

            for(int[] p : puzzle)
                result.add(new int[]{p[1], -p[0]});

            return normalize(result);
        }

        private void normalizeGroup(ArrayList<ArrayList<int[]>> blankGroup){
            for(ArrayList<int[]> blank :blankGroup){
                int minX = Integer.MAX_VALUE;
                int minY = Integer.MAX_VALUE;

                for(int[] b : blank){
                    minX = Math.min(minX, b[0]);
                    minY = Math.min(minY, b[1]);
                }

                for(int[] b : blank){
                    b[0] -= minX;
                    b[1] -= minY;
                }

                blank.sort((a,b)-> {
                    if(a[0] != b[0])
                        return a[0]- b[0];
                    else
                        return a[1] - b[1];
                });
            }
        }

        private ArrayList<int[]> normalize(ArrayList<int[]> group){
            ArrayList<int[]> result = new ArrayList<>();
            int minX = Integer.MAX_VALUE;
            int minY = Integer.MAX_VALUE;

            for(int[] g:group){
                minX = Math.min(minX, g[0]);
                minY = Math.min(minY, g[1]);
            }

            for(int[]g:group)
                result.add(new int[] {g[0]-minX,g[1]-minY});

            result.sort((a, b) ->{
                if(a[0]!=b[0])
                    return a[0] - b[0];
                return a[1] - b[1];
            });
            return result;
        }

        private void findPuzzle(int[][] table){
            ArrayDeque<int[]> q= new ArrayDeque<>();
            boolean[][] visited = new boolean[table.length][table[0].length];

            for(int i=0; i<table.length;i++){
                for(int j=0; j<table[0].length;j++){
                    if(visited[i][j])
                        continue;
                    if(table[i][j] == 0)
                        continue;

                    ArrayList<int[]> puzzle = new ArrayList<>();
                    q.add(new int[]{i, j});
                    puzzle.add(new int[]{i, j});
                    visited[i][j] = true;

                    while(!q.isEmpty()){
                        int[] current = q.poll();
                        int x = current[0];
                        int y = current[1];

                        for(int k= 0; k<4; k++){
                            int nx = x + dx[k];
                            int ny = y + dy[k];

                            if((0<= nx && nx < table.length) && (0<=ny && ny< table[0].length)){
                                if(!visited[nx][ny] && table[nx][ny] == 1){
                                    puzzle.add(new int[]{nx,ny});
                                    q.add(new int[]{nx, ny});
                                    visited[nx][ny] = true;
                                }
                            }
                        }
                    }

                    puzzleGroup.add(puzzle);
                }
            }

        }


        private void findBlank(int[][] gameBoard){
            ArrayDeque<int[]> q= new ArrayDeque<>();
            boolean[][] visited = new boolean[gameBoard.length][gameBoard[0].length];

            for(int i=0; i<gameBoard.length;i++){
                for(int j=0; j<gameBoard[0].length;j++){
                    if(visited[i][j])
                        continue;
                    if(gameBoard[i][j] == 1)
                        continue;

                    ArrayList<int[]> blank = new ArrayList<>();
                    q.add(new int[]{i, j});
                    blank.add(new int[]{i, j});
                    visited[i][j] = true;

                    while(!q.isEmpty()){
                        int[] current = q.poll();
                        int x = current[0];
                        int y = current[1];

                        for(int k= 0; k<4; k++){
                            int nx = x + dx[k];
                            int ny = y + dy[k];

                            if((0<= nx && nx < gameBoard.length) && (0<=ny && ny< gameBoard[0].length)){
                                if(!visited[nx][ny] && gameBoard[nx][ny] == 0){
                                    blank.add(new int[]{nx,ny});
                                    q.add(new int[]{nx, ny});
                                    visited[nx][ny] = true;
                                }
                            }
                        }
                    }

                    blankGroup.add(blank);
                }
            }

        }


    }



    public static void main(String[] args) {
        Solution sol = new Solution();

        int[][] gameBoard1 = {{1,1,0,0,1,0},{0,0,1,0,1,0},{0,1,1,0,0,1},{1,1,0,1,1,1},{1,0,0,0,1,0},{0,1,1,1,0,0}};
        int[][] table1 = {{1,0,0,1,1,0},{1,0,1,0,1,0},{0,1,1,0,1,1},{0,0,1,0,0,0},{1,1,0,1,1,0},{0,1,0,0,0,0}};

        int[][] gameBoard2 = {{0,0,0},{1,1,0},{1,1,1}};
        int[][] table2 = {{1,1,1},{1,0,0},{0,0,0}};

        System.out.println(sol.solution(gameBoard1, table1));
//        System.out.println(sol.solution(gameBoard2, table2));
    }

}

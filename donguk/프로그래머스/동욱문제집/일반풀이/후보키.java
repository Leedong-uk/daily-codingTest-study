package donguk.프로그래머스.동욱문제집.일반풀이;

import java.util.ArrayList;
import java.util.HashSet;

public class 후보키 {
    static class Solution{
        ArrayList<Integer> indexes;
        ArrayList<HashSet<Integer>> allCombination;
        ArrayList<HashSet<Integer>> candidates;

        public int solution(String[][] relation){
            int n = relation.length;
            int m = relation[0].length;
            candidates = new ArrayList<>();

//            indexes(후보키index) 초기화 -> {0,1,2,3,4,5,6,7}
            indexes = new ArrayList<>();
            for(int i=0; i<m; i++)
                indexes.add(i);

//            처음 만들 후보키 크기
            int colSize = 1;

            while(colSize<=m){

//                colSize에 대한 모든 후보키 조합 만들기
                allCombination = new ArrayList<>();
                comb(0,0,colSize,new int[colSize]);


                for(HashSet<Integer> r : allCombination){
//                    만든 모든 조합에 대해서 유일성 검사
                    HashSet<String> tmp = new HashSet<>();

                    for(int i= 0; i<n; i++){
                        String[] currentRow = relation[i];
                        StringBuilder sb = new StringBuilder();

                        for(int x:r)
                            sb.append(currentRow[x]).append("/");

                        tmp.add(sb.toString());
                    }

                    if(tmp.size() == n){
//                        최소성 검사
                        if(!candidates.isEmpty()){
                            boolean flag = false;
                            for(HashSet<Integer> candi : candidates){
                                if(r.containsAll(candi)){
                                    flag = true;
                                    break;
                                }
                            }
                            if(!flag)
                                candidates.add(r);
                        }else
                            candidates.add(r);
                    }

                }
                colSize++;
            }

            return candidates.size();
        }

        private void comb(int cnt , int start , int r, int[] tmp) {
            if(cnt == r){
                int[] clone = tmp.clone();
                HashSet<Integer> set = new HashSet<>();

                for(int x: clone){
                    set.add(x);
                }

                allCombination.add(set);
                return;
            }

            for(int i=start ; i<indexes.size(); i++){
                tmp[cnt] = indexes.get(i);
                comb(cnt + 1, i + 1, r, tmp);
            }

        }
    }

    public static void main(String[] args){
        Solution sol = new Solution();

        String[][] relation = {
                {"100","ryan","music","2"}
                ,{"200","apeach","math","2"}
                ,{"300","tube","computer","3"}
                ,{"400","con","computer","4"}
                ,{"500","muzi","music","3"}
                ,{"600","apeach","music","2"}
        };

        System.out.println(sol.solution(relation));
    }
}

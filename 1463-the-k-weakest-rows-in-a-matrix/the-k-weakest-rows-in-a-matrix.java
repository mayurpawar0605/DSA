class Solution {
    static class row implements Comparable<row>{
        int soldiers;
        int index;
        public row(int soldiers, int index){
            this.soldiers = soldiers;
            this.index = index;
        }
        @Override
        public int compareTo(row r){
            if(this.soldiers == r.soldiers){
                return this.index - r.index;
            }
            return this.soldiers - r.soldiers;
        }

    }
    public int[] kWeakestRows(int[][] mat, int k) {

        PriorityQueue<row> pq = new PriorityQueue<>();

        for(int i = 0; i < mat.length; i++){
            int count = 0;
            for(int j = 0; j <mat[0].length; j++){
                if(mat[i][j] == 1){
                    count ++;
                }else{
                    break;
                }
            }
            pq.add(new row(count , i));
        }

        int ans[] = new int[k];
        for(int i = 0; i < k; i++){
            ans[i] = pq.remove().index;
        }
        return ans;
    }
}
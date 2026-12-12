class Solution {
    public int eraseOverlapIntervals(int[][] intervals) {
        
        Arrays.sort(intervals, Comparator.comparingDouble(o -> o[1]));

        int prevEnd = intervals[0][1];
        int count = 0;

        for(int i = 1; i < intervals.length; i++){
            if(intervals[i][0] >= prevEnd){
                prevEnd = intervals[i][1];
            }else{
                count++;
            }
        }
        return count;
    }
}
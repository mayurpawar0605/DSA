class Solution {
    public int findLongestChain(int[][] pairs) {
        
        Arrays.sort(pairs,Comparator.comparingDouble(o -> o[1]));
        int n = pairs.length;
        
        int lastEnd = pairs[0][1];
        int count = 1;

        for (int[] pair : pairs) {
            if (pair[0] > lastEnd) {
                count++;
                lastEnd = pair[1];
            }
        }

        return count;
    }
}
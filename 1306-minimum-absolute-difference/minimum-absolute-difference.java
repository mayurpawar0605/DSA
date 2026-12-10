class Solution {
    public List<List<Integer>> minimumAbsDifference(int[] arr) {
        
        Arrays.sort(arr);
        int n = arr.length;

        int minDiff = Integer.MAX_VALUE;
        for(int i = 0; i < n - 1; i++){
            // int diff = Math.abs(arr[i + 1] - arr[i]);
            minDiff = Math.min(minDiff, arr[i + 1] - arr[i]);
        }

        List<List<Integer>> ans = new ArrayList<>();

        for(int i = 0; i < n - 1; i++){
            if(arr[i + 1] - arr[i] == minDiff){
                List<Integer> temp = new ArrayList<>();
                temp.add(arr[i]);
                temp.add(arr[i + 1]);
                
                ans.add(new ArrayList<>(temp));
            }
        }
        return ans;
    }
}
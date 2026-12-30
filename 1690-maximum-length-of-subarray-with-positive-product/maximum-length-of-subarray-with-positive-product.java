class Solution {
    public int getMaxLen(int[] nums) {
        
        int n = nums.length;
        int frontSign = 1;
        int frontStartIdx = 0;

        int backSign = 1;
        int backStartIdx = n-1;

        int length = 0;

        for(int i = 0; i < n; i++){
            frontSign *= nums[i] < 0 ? -1 : 1;
            if(nums[i] == 0) {
                frontSign = 0;
            }
            backSign *= nums[n-i-1] < 0 ? -1 : 1;
            if(nums[n-i-1] == 0){
                backSign = 0;
            }

            if(frontSign > 0){
                length = Math.max(length,i - frontStartIdx + 1);
            }
            if(backSign > 0){
                length = Math.max(length,backStartIdx - (n - 1 - i) + 1);
            }

            if(frontSign == 0){
                frontSign = 1;
                frontStartIdx = i + 1;
            }
            if(backSign == 0){
                backSign = 1;
                backStartIdx = n-1-i-1;
            }
        }
        return length;
    }
}
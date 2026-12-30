class Solution {
    public int arraySign(int[] nums) {
        //count -ve values int array 
        //if that are multiple of 2 -> prod is +ve else -ve
        //if any 0 in array prod is zero

        int negativeCount = 0;
        
        for(int num : nums){
            if(num == 0){
                return 0;
            }
            if(num < 0){
                negativeCount++;
            }
        }
        return negativeCount % 2 == 0 ? 1 : -1;

    }
}
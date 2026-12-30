class Solution {
    public int maxProduct(int[] nums) {
        // Arrays.sort(nums);
        // int n = nums.length;
        // return (nums[n-1] - 1) * (nums[n-2] - 1);

        // PriorityQueue<Integer> pq = new PriorityQueue<>(Comparator.reverseOrder());
        // for(int num : nums){
        //     pq.add(num);
        // }
        // return (pq.remove() - 1) * (pq.remove() - 1); 

        int max = -1;
        int secondMax = -1;

        for(int num : nums){
            if(num >= max){
                secondMax = max;
                max = num;
            }else{
                secondMax = Math.max(secondMax,num);
            }
        }
        return (max - 1) * (secondMax - 1);
    }
}
class Solution {
    public int maxProduct(int[] nums) {
        // Arrays.sort(nums);
        // int n = nums.length;
        // return (nums[n-1] - 1) * (nums[n-2] - 1);

        PriorityQueue<Integer> pq = new PriorityQueue<>(Comparator.reverseOrder());
        for(int num : nums){
            pq.add(num);
        }
        return (pq.remove() - 1) * (pq.remove() - 1); 
    }
}
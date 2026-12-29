class Solution {
    static class Info implements Comparable<Info> {
        int index;
        int num;

        public Info(int num, int index) {
            this.num = num;
            this.index = index;
        }

        @Override
        public int compareTo(Info i) {
            return i.num - this.num;
        }
    }

    public int[] maxSlidingWindow(int[] nums, int k) {
        
        PriorityQueue<Info> pq = new PriorityQueue<>();
        int n = nums.length;
        int[] ans = new int[n-k+1];

        for(int i = 0; i <k;i++){
            pq.add(new Info(nums[i],i));
        }
        ans[0] = pq.peek().num;

        int idx = 1;
        for(int i = k; i <n;i++){
            pq.add(new Info(nums[i],i));

            while(pq.peek().index <= i - k){
                pq.remove();
            }
            ans[idx++] = pq.peek().num;
        }
        return ans;
    }
}
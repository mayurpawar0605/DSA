class Solution {


    // static class Info implements Comparable<Info> {
    //     int index;
    //     int num;

    //     public Info(int num, int index) {
    //         this.num = num;
    //         this.index = index;
    //     }

    //     @Override
    //     public int compareTo(Info i) {
    //         return i.num - this.num;
    //     }
    // }

    // public int[] maxSlidingWindow(int[] nums, int k) {
        
    //     PriorityQueue<Info> pq = new PriorityQueue<>();
    //     int n = nums.length;
    //     int[] ans = new int[n-k+1];

    //     for(int i = 0; i <k;i++){
    //         pq.add(new Info(nums[i],i));
    //     }
    //     ans[0] = pq.peek().num;

    //     int idx = 1;
    //     for(int i = k; i <n;i++){
    //         pq.add(new Info(nums[i],i));

    //         while(pq.peek().index <= i - k){
    //             pq.remove();
    //         }
    //         ans[idx++] = pq.peek().num;
    //     }
    //     return ans;
    // }





    // public int[] maxSlidingWindow(int[] nums, int k) {
    //     int n = nums.length;
    //     int[] ans = new int [n-k + 1];
    //     Deque<Integer> q = new ArrayDeque<>();

    //     for(int i = 0; i < k; i++){
    //         while(!q.isEmpty() && nums[q.getLast()] < nums[i]){
    //             q.removeLast();
    //         }
    //         q.addLast(i);
    //     }

    //     ans[0] = nums[q.getFirst()];
    //     int idx = 1;

    //     for(int i = k ; i < n; i++){
    //         while(!q.isEmpty() && nums[q.getLast()] < nums[i]){
    //             q.removeLast();
    //         }
    //         if(!q.isEmpty() && q.getFirst() <= i-k){
    //             q.removeFirst();
    //         }
    //         q.addLast(i);
    //         ans[idx++] = nums[q.getFirst()]; 
    //     }
    //     return ans;

    //     // for(int i = 0; i < n-k+1; i++){
    //     //     int max = Integer.MIN_VALUE;
    //     //     for(int j = i; j < i+k; j++){
    //     //         max = Math.max(max,nums[j]);
    //     //     }
    //     //     ans[i] = max;
    //     // }
    //     // return ans;
    // }


    public int[] maxSlidingWindow(int[] nums, int k) {
        int n = nums.length;
        Deque<Integer> dq = new ArrayDeque<>();

        for(int i = 0; i < k; i++){
            while(!dq.isEmpty() && nums[dq.getLast()] < nums[i]){
                dq.removeLast();
            }
            dq.addLast(i);
        }

        int ans[] = new int [n-k+1];
        ans[0] = nums[dq.getFirst()];

        for(int i = k; i < n;i++){
            if(!dq.isEmpty() && dq.getFirst() <= i-k){
                dq.removeFirst();
            }
            while(!dq.isEmpty() && nums[dq.getLast()] < nums[i]){
                dq.removeLast();
            }
            dq.addLast(i);

            ans[i-k+1] = nums[dq.getFirst()];
        }
        return ans;
    }
}
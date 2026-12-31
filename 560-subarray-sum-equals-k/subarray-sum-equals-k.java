class Solution {
    public int subarraySum(int[] nums, int k) {

        // // PREFIX SUM 
        // //store sum in map with occurance 
        // //if sum is present in map count increase with value associated with sum 
        // //if not check next 
        // //ensure map initialize with 0,1

        // int n = nums.length;
        // int sum = 0;
        // int count = 0;

        // Map<Integer,Integer> map = new HashMap<>();
        // map.put(0,1);

        // for(int i =0; i< n; i++){
        //     sum += nums[i];

        //     //x-k 
        //     int remaining = sum - k;
        //     if(map.containsKey(remaining)){
        //         count += map.get(remaining);
        //     }

        //     map.put(sum, map.getOrDefault(sum,0)+1);
        // }
        // return count;


















        HashMap<Integer,Integer> map = new HashMap<>();
        int sum = 0;
        map.put(sum,1); //sum , count
        int count  = 0;
        for(int num : nums){
            sum += num;
            if(map.containsKey(sum - k)){
                count += map.get(sum - k);
            }
            map.put(sum,map.getOrDefault(sum,0) + 1);
        }
        return count;
    }

}
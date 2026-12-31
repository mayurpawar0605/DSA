class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        Set<Integer> set = new HashSet<>();

        for(int num : nums1) {
            set.add(num);
        }

        int i = 0;
        
        for(int num : nums2) {
            if(set.contains(num)){
                nums1[i++] = num;
                set.remove(num);
            }
        }
        int ans[] = new int[i];
        for(int j = 0; j < i; j++){
            ans[j] = nums1[j];
        }

        return ans;
    }
}
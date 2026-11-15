class Solution {
    public int numOfSubarrays(int[] arr) {
        int n = arr.length;
        int count = 0;
        // for(int i = 0; i < n; i++){
        //     int sum  =0;
        //     for(int j = i; j < n;j++){
        //         sum += arr[j];
        //         if(sum % 2 != 0){
        //             count++;
        //         }
        //     }
        // }
        int evenCount = 1;
        int oddCount = 0;
        int sum = 0;
        int M = (int)Math.pow(10, 9) + 7;


        for(int  i = 0; i < n; i++){
            sum += arr[i];

            if(sum % 2 == 0){
                //if sum is even 
                evenCount++;
                count = (count + oddCount) % M;
            }else{
                //if sum is odd
                oddCount++;
                count = (count + evenCount) % M;
            }
        }
        return count;
    }
}
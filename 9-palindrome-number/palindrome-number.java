class Solution {
    
    // public int reverse (int n){
    //     int ans = 0;
    //     while(n!=0){
    //         int digit = n % 10;
    //         ans = ans * 10 + digit;
    //         n = n / 10;
    //     }
    //     return ans;
    // }
    public boolean isPalindrome(int x) {

        if(x < 0){
                return false;
        }
        String num = Integer.toString(x);
        int i = 0;
        int j = num.length() - 1;


        while (i <= j) {
            if (num.charAt(i) != num.charAt(j)) {
                return false;
            }
            i++;
            j--;
        }
        return true;


        // if(x < 0){
        //         return false;
        // }
        // else if(x == reverse(x)){
        //     return true;
        // }
        // else{
        //     return false;
        // }
    }
}
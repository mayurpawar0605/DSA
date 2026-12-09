class Solution {
    public int lengthOfLastWord(String s) {
        int n = s.length();
        int ans = 0;

        int i = 0;
        while(i  < n){
            while(i < n && s.charAt(i) == ' '){
                i++;
            }

            if(i >= n){
                return ans;
            }
            else{
                ans = 0;
            }

            int j = i;
            while(j < n && s.charAt(j) != ' '){
                ans++;
                j++;
            }
            i = j;
        }
        return ans;
    }
}
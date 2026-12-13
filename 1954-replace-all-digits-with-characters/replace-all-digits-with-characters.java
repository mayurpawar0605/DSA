class Solution {
    char shift(char ch, char digit){
        int digit1 = ch - 'a';
        int digit2 = digit - '0';

        int sum = digit1 + digit2;
        if(sum > 122){
            sum = sum - 26;
        }

        char ans = (char)(sum +'a');
        return ans;
    }
    public String replaceDigits(String s) {
        StringBuilder ans = new StringBuilder();
        
        int n = s.length();

        int  i = 0;
        while(i < n){
            char ch = s.charAt(i);
            i++;
            ans.append(ch);
            if(i == n){
                break;
            }
            ans.append(shift(ch ,s.charAt(i)));
            i++;
        }
        return ans.toString();
    }
}
class Solution {
    public int prefixCount(String[] words, String pref) {
        

        int count  = 0;

        for(String s : words){
            if(s.length() < pref.length()){
                continue;
            }
            int i = 0;
            for( ; i < pref.length(); i++){
                if(s.charAt(i) != pref.charAt(i)){
                    break;
                }
            }
            if(i == pref.length()){
                count++;
            }
        }
        return count;
    }
}
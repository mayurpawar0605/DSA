class Solution {
    public String longestWord(String[] words) {
        Arrays.sort(words);

        Set<String> set = new HashSet<>();
        for(String s : words){
            set.add(s);
        }

        String ans = "";
        for(String s: words){
            boolean notAns = false;
            for(int i = 0; i < s.length(); i++){
                if (!set.contains(s.substring(0, i + 1))) {
                    notAns = true;
                    break;
                }
            }
            if(!notAns){
                if(ans.length() < s.length()){
                    ans = s;
                }
            }
        }
        return ans;
    }
}
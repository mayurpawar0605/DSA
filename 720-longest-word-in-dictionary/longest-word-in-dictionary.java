class Solution {
    public String longestWord(String[] words) {
        Arrays.sort(words);

        Set<String> set = new HashSet<>();
        for(String s : words){
            set.add(s);
        }

        String possibleAns = "";
        for(String s: words){
            StringBuilder ans = new StringBuilder();
            boolean notAns = false;
            for(int i = 0; i < s.length(); i++){
                ans.append(s.charAt(i));
                if(!set.contains(ans.toString())){
                    notAns = true;
                    break;
                }
            }
            if(!notAns){
                // if(possibleAns.length() < ans.length()){
                //     if(possibleAns.length() == ans.length()){
                //         //find lexicographically smaller
                //         String curr = ans.toString();
                //         for(int i = 0; i < possibleAns.length(); i++){
                //             if(possibleAns.charAt(i) != curr.charAt(i)){
                //                 if(possibleAns.charAt(i) > curr.charAt(i)){
                //                     possibleAns = curr;
                //                 }
                //                 break;
                //             }
                //         }
                //     }else{
                //          possibleAns = ans.toString();
                //     }
                   
                // }
                if(possibleAns.length() < ans.length()){
                    possibleAns = ans.toString();
                }
            }
        }
        return possibleAns;
    }
}
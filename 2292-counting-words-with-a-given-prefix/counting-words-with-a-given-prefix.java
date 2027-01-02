class Solution {
    public int prefixCount(String[] words, String pref) {
        

        // int count  = 0;

        // for(String s : words){
        //     if(s.length() < pref.length()){
        //         continue;
        //     }
        //     int i = 0;
        //     for( ; i < pref.length(); i++){
        //         if(s.charAt(i) != pref.charAt(i)){
        //             break;
        //         }
        //     }
        //     if(i == pref.length()){
        //         count++;
        //     }
        // }
        // return count;

        int n = pref.length();
        Map<String,Integer> map = new HashMap<>();

        for(String s : words){
            if(s.length() < pref.length()){
                continue;
            }
            StringBuilder ans = new StringBuilder();
            for(int i = 0; i < n; i++){
                ans.append(s.charAt(i));
            }
            map.put(ans.toString(), map.getOrDefault(ans.toString(),0) + 1);
        }

        if(map.containsKey(pref)){
            return map.get(pref);
        }else{
            return 0;
        }        
    }
}
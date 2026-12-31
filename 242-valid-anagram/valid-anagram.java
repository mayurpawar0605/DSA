class Solution {
    public boolean isAnagram(String s, String t) {
        int n = s.length();
        int m = t.length();
        if(n != m){
            return false;
        }
        Map<Character,Integer> map = new HashMap<>();
        for(char ch : t.toCharArray()){
            map.put(ch,map.getOrDefault(ch,0) + 1);
        }

        for(char ch : s.toCharArray()){
            if(!map.containsKey(ch)){
                return false;
            }
            if(map.get(ch) <= 0){
                return false;
            }
            map.put(ch,map.get(ch) - 1);
        }

        return true;
    }
}
class Solution {
    static class Node {
        Node[] children = new Node[26];
        int freq = 1;

        public Node(){
            for(int i = 0 ; i < 26 ; i++){
                children[i] = null;
            }
        }
    }
    public static Node root = new Node();

    public static void insert(String word){
        Node curr = root;
        for(int i = 0 ; i < word.length(); i++){
            int index = word.charAt(i) - 'a';
            if(curr.children[index] == null){
                curr.children[index] = new Node();
            }else{
                curr.children[index].freq++;
            }
            curr = curr.children[index];
        }
    }

    public int prefixCount(String[] words, String pref) {

        
        int count = 0;

        for(String s : words){
            if(s.startsWith(pref)){
                count++;
            }
        }

        return count;




        //using trie
        // root = new Node();
        // root.freq = 0;

        // for(String s : words){
        //     insert(s);
        // }

        // Node curr = root;

        // for(char ch : pref.toCharArray()){

        //     if(curr.children[ch-'a'] != null){
        //         curr = curr.children[ch-'a'];
        //     }else{
        //         return 0;
        //     }
        // }
        // return curr.freq;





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





        // int n = pref.length();
        // Map<String,Integer> map = new HashMap<>();

        // for(String s : words){
        //     if(s.length() < pref.length()){
        //         continue;
        //     }
        //     StringBuilder ans = new StringBuilder();
        //     for(int i = 0; i < n; i++){
        //         ans.append(s.charAt(i));
        //     }
        //     map.put(ans.toString(), map.getOrDefault(ans.toString(),0) + 1);
        // }

        // if(map.containsKey(pref)){
        //     return map.get(pref);
        // }else{
        //     return 0;
        // }        
    }
}
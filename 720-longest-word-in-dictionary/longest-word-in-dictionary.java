class Solution {

    static class Node{
        Node children[] = new Node[26];
        boolean eow = false;
    }
    public static Node root = new Node();

    public static void insert(String s){
        Node curr = root;
        for(int i = 0; i< s.length(); i++){
            int index = s.charAt(i) - 'a';
            if(curr.children[index] == null){
                curr.children[index] = new Node();
            }
            curr = curr.children[index];
        }
        curr.eow = true;
    }

    public static String ans = "";

    public static void find(Node root, StringBuilder temp){
        if(root == null){
            return;
        }
        for(int i = 0; i < 26; i++){
            if(root.children[i] != null && root.children[i].eow == true){
                char ch = (char)(i+'a');
                temp.append(ch);
                if(temp.length() > ans.length()){
                    ans = temp.toString();
                }
                find(root.children[i],temp);
                temp.deleteCharAt(temp.length() - 1);
            }
            
        }
    }
    public String longestWord(String[] words) {
        root = new Node();
        ans = "";

        for(String s : words){
            insert(s);
        }

        find(root,new StringBuilder());

        return ans;









        // Arrays.sort(words);

        // Set<String> set = new HashSet<>();
        // for(String s : words){
        //     set.add(s);
        // }

        // String ans = "";
        // for(String s: words){
        //     boolean notAns = false;
        //     for(int i = 0; i < s.length(); i++){
        //         if (!set.contains(s.substring(0, i + 1))) {
        //             notAns = true;
        //             break;
        //         }
        //     }
        //     if(!notAns){
        //         if(ans.length() < s.length()){
        //             ans = s;
        //         }
        //     }
        // }
        // return ans;
    }
}
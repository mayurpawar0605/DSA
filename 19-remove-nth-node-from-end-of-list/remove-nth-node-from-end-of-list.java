/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public ListNode removeNthFromEnd(ListNode head, int n) {
        
        //find length of list
        int length = 0;
        ListNode temp = head;
        while(temp != null){
            temp = temp.next;
            length++;
        }

        int pos = length - n + 1;
        if(pos == 0){
            return head;
        }
        if(pos == 1){
            return head.next;
        }

        ListNode prev = head;
        ListNode curr = head.next;

        for(int i = 1; i<pos - 1;i++){
            prev = curr;
            curr = curr.next;
        }

        prev.next = curr.next;
        curr.next = null;

        return head;



    }
}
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
    public ListNode removeNodes(ListNode head) {
        ListNode curr = head;
        ListNode prev = null;
        while(curr != null){
            ListNode nextt = curr.next;
            curr.next = prev;
            prev = curr;
            curr = nextt;
        }
        ListNode start = prev;
        int maxi = prev.val;
        while(start != null && start.next != null){
            if(start.next.val < maxi){
                start.next = start.next.next;
            }else{
                start = start.next;
                maxi = start.val;
            }
        }
        curr = prev;
        prev = null;

        while (curr != null) {
            ListNode nextt = curr.next;
            curr.next = prev;
            prev = curr;
            curr = nextt;
        }

        return prev;
    }
}
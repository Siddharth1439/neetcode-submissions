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
    public void reorderList(ListNode head) {
        if(head == null || head.next == null) return;

        //Mid
        ListNode slow = head;
        ListNode fast = head;
        while(fast !=null && fast.next != null){
            fast = fast.next.next;
            slow = slow.next;
        }
        //split
        ListNode Second = slow.next;
        slow.next = null;

        //Reverse Second one

        ListNode prev = null;
        ListNode next = null;
        ListNode curr = Second;
        while(curr != null){
            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        //Merge
        ListNode first = head;
        while(prev != null){
            ListNode temp1 = first.next;
            ListNode temp2 = prev.next;

            first.next = prev;
            prev.next = temp1;

            first = temp1;
            prev = temp2;
        }
    }
}

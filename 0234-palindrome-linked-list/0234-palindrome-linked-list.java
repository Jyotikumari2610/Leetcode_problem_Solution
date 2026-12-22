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
    public boolean isPalindrome(ListNode head) {
        ListNode slow=head;
        ListNode fast=head;
        ListNode prev=null;
        while(fast!=null && fast.next!=null){
            prev=slow;
            slow=slow.next;
            fast=fast.next.next;
       }
        if (fast != null) {
            slow = slow.next;
        }

        if(prev!=null){
            prev.next=null;
       }
       ListNode first=head;
       ListNode second=slow;
       ListNode previous=null;
       while(second!=null){
        ListNode next=second.next;
        second.next=previous;
        previous=second;
        second=next;
       }
       second=previous;
       while(first!=null&& second!=null){
        if(first.val!=second.val){
            return false;
        }
        first=first.next;
        second=second.next;
       }
        return second==null;
       
    }
}
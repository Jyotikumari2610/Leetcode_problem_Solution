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
    public ListNode swapPairs(ListNode head) {
        if(head==null || head.next==null){
            return head;
        }
     /*   ListNode temp=head.next;
        head.next=swapPairs(temp.next);
        temp.next=head;
        return temp;
        */
        ListNode first =head;
        ListNode second=head.next;
        head=second;
        while(first!=null && second!=null){
            first.next=second.next;
            second.next=first;
            if(first.next==null|| first.next.next==null){
                  break;
            }
            ListNode prev=first;
            first=first.next;
            second=first.next;
            
            prev.next=second;
        }
        return head;
    }
}
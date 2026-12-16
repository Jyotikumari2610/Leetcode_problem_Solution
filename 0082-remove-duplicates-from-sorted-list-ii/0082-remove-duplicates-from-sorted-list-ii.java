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
    public ListNode deleteDuplicates(ListNode head) {
        ListNode dummy=new ListNode(0);
        dummy.next=head;
        ListNode prev=dummy;
        ListNode current=head;
        while(current!=null){
            if(current.next!=null && current.val==current.next.val){
                while(current.next!=null && current.val==current.next.val){ 
                current=current.next;
                }
                prev.next=current.next;
            }else{
                prev=prev.next;
            }
            current=current.next;
        }
        return dummy.next;
    }
    /*ListNode deletePosition(ListNode head){
        int pos=1;
        if(pos==1){
            return head.next;
        }
        ListNode temp=head;
        for(int i=1;i<pos-1;i++){
            temp=temp.next;
        }
        temp.next=temp.next.next;
        return head;
    }*/
}
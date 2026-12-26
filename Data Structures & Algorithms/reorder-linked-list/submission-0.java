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
    if(head==null || head.next==null) return;
    ListNode slow=head;
    ListNode fast=head;
    while(fast.next!=null && fast.next.next!=null){
        slow=slow.next;
        fast=fast.next.next; 
    }
    ListNode rev=reorder(slow.next);
    slow.next=null;

    slow=head;


    while(slow!=null && rev!=null){
       ListNode temp1=slow.next;
       ListNode temp2=rev.next;

       slow.next=rev;
       rev.next=temp1;

       slow=temp1;
       rev=temp2;
    }
   
    }
        private ListNode reorder(ListNode head){
        if(head==null || head.next==null) return head;
        ListNode node=head;
        ListNode prev=null;
        while(node!=null){
            ListNode temp=node.next;
            node.next=prev;
            prev=node;
            node=temp;
            }    
            return prev;}
}

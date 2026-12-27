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
        if(head==null) return head;
        ListNode temp=head;
        int i=0;
        while(temp!=null){
            if(temp!=null)temp=temp.next;
            i++;
        }
        temp=head;
        ListNode prev=new ListNode(0);
        prev.next=head;
        ListNode ans=prev;
        for(int j=0;j<=i-n;j++){
            if(j==i-n) {
                prev.next=temp.next;
                temp.next=null;
                temp=prev.next;
                prev=prev.next;
            }else{
                prev.next=temp;
                if(temp.next!=null) temp=temp.next;
                prev=prev.next;
            }
        }
        return ans.next;
    }
}

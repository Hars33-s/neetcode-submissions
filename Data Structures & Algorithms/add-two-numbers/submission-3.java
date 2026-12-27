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
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
      ListNode ans=new ListNode(0);
      ListNode res=ans;
      int carry=0;
      while(l1!=null && l2!=null){
        int v1=l1.val;
        int v2=l2.val;

        int sum=v1+v2+carry;
        ans.next=new ListNode(sum%10);
        ans=ans.next;
        carry=(sum)/10;

        l1=l1.next;
        l2=l2.next;
      }  
      while(l1!=null){
       ans.next=new ListNode((l1.val + carry)%10);
       ans=ans.next;
       carry=(l1.val + carry )/10; 
       l1=l1.next;
       
      }
      while(l2!=null){
       ans.next=new ListNode((l2.val + carry)%10);
       ans=ans.next;
       carry=(l2.val+carry )/10; 
       l2=l2.next;
       
      }
      if(carry == 1){ans.next=new ListNode(1); } 
        return res.next;
    }

}

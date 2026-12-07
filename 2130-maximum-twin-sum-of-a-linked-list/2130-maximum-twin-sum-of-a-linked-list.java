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
    public int pairSum(ListNode head) {
               ListNode f=head.next.next;
         ListNode s=head;
        while(f!=null&&f.next!=null){
            f=f.next.next;
            s=s.next;

        }
         ListNode nh=s.next;
        s.next=null;
         ListNode prev=null;
         ListNode pres=nh;
        while(pres!=null){
            ListNode curr=pres.next;
            pres.next=prev;
            prev=pres;
            pres=curr;
        }
         ListNode rh=prev;
         ListNode t=head;
        int sum=0;
        int max=Integer.MIN_VALUE;
        while(t!=null&&rh!=null){
            sum=t.val+rh.val;
            max=Math.max(max,sum);
            t=t.next;
            rh=rh.next;
        }
        return max;
    }
}
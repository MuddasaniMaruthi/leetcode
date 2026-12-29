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
    public ListNode reverseKGroup(ListNode head, int k) {
        ListNode dummy=new ListNode(0);
        ListNode node=dummy;
        int l=0;
        ListNode temp=head;
        while(temp!=null){
            l++;
            temp=temp.next;
        }
        int ans=l-l%k;
        ListNode t=head;
        int c=0;
        Stack<Integer>st=new Stack<>();
        for(int i=1;i<=ans;i++){
            st.push(t.val);
            t=t.next;
            c++;
            if(c==k){
                while(!st.isEmpty()){
                    node.next=new ListNode(st.pop());
                    node=node.next;
                }
                c=0;
            }
        }
        
        while(t!=null){
            node.next=t;
            node=node.next;
            t=t.next;
        }
        return dummy.next;
    }
}
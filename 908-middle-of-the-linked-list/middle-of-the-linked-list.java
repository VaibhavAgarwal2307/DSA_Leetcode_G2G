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
    public ListNode middleNode(ListNode head) {
        
        ListNode current=head;

        int c=0, k=0;

        while(current!=null)
        {
            current=current.next;
            c++;
        }

        current=head;

        while(k!=c/2)
        {
            current=current.next;
            k++;
        }
        return current;
    }
}
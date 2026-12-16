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
        // Solution 1: Iterate thru the list to get the length of the list
        // Then got to one index before the node you want to delete i.e. len-n-1
        // Then delete the node

        // Solution 2: Can you do it in a single pass?
        // Introduce a new pointer temp (pointing to head) when curr (which is iterating the list) goes to from 0 to nth index. Then move curr till end of list. Then temp.next is the element we want to remove
        ListNode dummy=new ListNode();
        dummy.next=head;
        ListNode curr=dummy;
        int i=0;
        while(i<n){
            curr=curr.next;
            i++;
        }
        ListNode temp=dummy;
        while(curr.next!=null){
            temp=temp.next;
            curr=curr.next;
        }

        temp.next=temp.next.next;

        return dummy.next;
    }
}

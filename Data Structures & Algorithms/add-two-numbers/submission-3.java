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

        // Make l1 the longer list so we only ever write into l1
        if (length(l2) > length(l1)) {
            ListNode t = l1;
            l1 = l2;
            l2 = t;
        }
        ListNode curr1 = l1, curr2=l2, prev=null;
        int carry = 0;

        while (curr1 != null) {
            int sum = curr1.val + (curr2 != null ? curr2.val : 0) + carry;
            curr1.val = sum % 10;
            carry = sum / 10;

            prev = curr1;
            curr1 = curr1.next;
            if (curr2 != null) curr2 = curr2.next;
        }

        if (carry > 0) prev.next = new ListNode(carry);  // the only new node
        return l1;
    }


    private int length(ListNode node) {
        int len = 0;
        while (node != null) {
            len++;
            node = node.next;
        }
        return len;
    }
}

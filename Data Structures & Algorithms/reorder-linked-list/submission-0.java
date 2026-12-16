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
        // 1st solution: create a new reverse list and then keep merging till you find the same node i.e. around mid
        // This solution takes O(n) space

        // 2nd solution: try to find mid
        // then reverse the list of elements found after mid
        // then merge the 2 lists
        
        // mid: on even and odd length: [1,2,3,4] and [1,2,3,4,5]
        ListNode slow=head, fast = head;
        while(fast.next!=null && fast.next.next!=null){
            slow=slow.next;
            fast=fast.next.next;
        }
        // next pointer of slow is the start of list which needs to be reversed
        ListNode head2 = slow.next;

        // Now reverse the list
        // [1,2]-> [2,1]
        ListNode prev=null, curr=head2;
        while(curr!=null){
            ListNode temp = curr.next;
            curr.next = prev;
            prev=curr;
            curr=temp;
        }
        // now prev stores the index to head of reversed LL.
        // make the end of 1st list as null
        slow.next=null;
        // Merge the 2 lists:
        // Even: 1->2 & 4->3
        // Odd: 1->2->3 & 4->3
        ListNode curr1 = head, curr2 = prev;
        while(curr1!=null && curr2!=null){
            ListNode nextCurr1= curr1.next;
            ListNode nextCurr2 = curr2.next;
            curr1.next=curr2;
            curr2.next=nextCurr1;
            curr1=nextCurr1;
            curr2=nextCurr2;
        }
    }
}

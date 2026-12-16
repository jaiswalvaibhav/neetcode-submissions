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
    public boolean hasCycle(ListNode head) {
        // Easy way is to store each node in a hashmap along with index and then keep check next node in the map
        // But it takes O(n) Space Complexity

        // Optimised approach will be to use O(1) S.C.
        // We can use slow and fast node, where slow moves to next as slow.next but fast moves in 2 steps i.e. fast.next.next, if the circle exists, fast will catch slow before slow reaches last node
        // Hence the relative speed is 1, thus the distance between them will keep reducing by 1. Eg. d, d-1, d-2, d-3......3,2,1
        // Stop if fast reaches null or if fast catches up with slow.
        // Here, we also need to think about the case when distance is even and odd

        ListNode slow= head;
        ListNode fast = head;
        boolean isCycle=false;
        while(fast!=null && fast.next!=null){
            slow=slow.next;
            fast=fast.next.next;
            if(slow==fast){
                isCycle = true;
                break;
            }
        }

        return isCycle;
    }
}

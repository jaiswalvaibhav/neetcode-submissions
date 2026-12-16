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
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        // Sort the array by comparing elements one by one from both list and then appending them to a new one
        // The first node had to be picked up from the 2 lists. If list1's first node is smaller, then ue it as the first node and then for 2nd place start from comparing list1's 2nd node and list2's 1st node.
        // The smarter version would be to create temp node and then keep on placing the element in ascending order
        // Then return temp.next as the answer

        ListNode first = new ListNode();
        ListNode curr = first;

        ListNode temp;
        while(list1!=null && list2!=null){
            if(list1.val<=list2.val){
                temp = list1;
                list1=list1.next;
            }
            else{
                temp = list2;
                list2=list2.next;
            }
            curr.next=temp;
            curr=curr.next;
        }

        if(list1==null){
            curr.next=list2;
        }
        else{
            curr.next=list1;
        }

        return first.next;
    }
}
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
        ListNode curr1 = l1, curr2=l2, prev=null;
        int int1, int2, temp, digit, carry=0;
        while(curr1!=null || curr2!=null){
            if(curr1!=null)
                int1=curr1.val;
            else
                int1=0;
                

            if(curr2!=null)
                int2=curr2.val;
            else
                int2=0;
            
            temp = int1+int2+carry;
            digit = temp%10;
            carry = temp/10;

            if(curr1!=null && curr2!=null){
                curr1.val = digit;
                prev = curr1;
                curr1=curr1.next;
                curr2 = curr2.next;
            }
            else if(curr1!=null && curr2==null){
                curr1.val = digit;
                prev = curr1;
                curr1=curr1.next;
            }
            else if(curr1==null && curr2!=null){
                prev.next = curr2;
                curr2.val = digit;
                prev = curr2;
                curr2 = curr2.next;
            }
            else
                prev.next = new ListNode(carry);

            

        }
        if(carry>0){
            prev.next= new ListNode(carry);
        }
        return l1;
        
    }
}

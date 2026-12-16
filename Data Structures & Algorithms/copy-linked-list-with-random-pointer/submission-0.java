/*
// Definition for a Node.
class Node {
    int val;
    Node next;
    Node random;

    public Node(int val) {
        this.val = val;
        this.next = null;
        this.random = null;
    }
}
*/

class Solution {
    public Node copyRandomList(Node head) {
        /* 
        Solution 1:
        Run thru the original list twice:
        1) In 1st run, create the new nodes and store then with k->v: old node-> new node in hashmap
        2) In 2nd run on original list, store the next and random nodes in new list nodes

        Solution 2: Try to optimise without using hashmap
        */

        HashMap <Node, Node> map = new HashMap<>();
        Node curr = head;
        while(curr!=null){
            map.put(curr, new Node(curr.val));
            curr=curr.next;
        }
        curr = head;
        Node currN;
        while(curr!=null){
            // Node n = map.get(curr.next);
            // Node r = map.get(curr.random);
            currN= map.get(curr);
            currN.next= map.get(curr.next);
            currN.random= map.get(curr.random);
            curr=curr.next;
        }

        return map.get(head);

    }
}

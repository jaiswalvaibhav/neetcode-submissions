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
        */


        /* 
        // Solution 1:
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
        */

        /*
        Solution 2: Try to optimise without using hashmap's space. And see how to find the random node of copy node
        What could be the alternative of the hashmap without using any extra space?
        Ans: Try to place the copy nodes next to each orginal node. Then the 1st copy node's random node will be the next element to 1st original node's random.
        Once all copy nodes are filled, delete the original nodes
        */

        if (head == null) return null;

        //construct copy nodes in same list
        Node curr = head;
        Node temp;
        while(curr!=null){
            temp = curr.next;
            curr.next = new Node(curr.val);
            curr.next.next=temp;
            curr=curr.next.next;
        }

        // populate random
        curr = head;
        while(curr!=null){
            temp=curr.random;
            curr.next.random=(temp!=null)?temp.next:null;
            curr=curr.next.next;
        }

        // now delete the original nodes
        Node ans = head.next;
        curr=head.next;
        while(curr.next!=null){
            temp = curr.next.next;
            curr.next=temp;
            curr=curr.next;
        }

        return ans;

    }
}

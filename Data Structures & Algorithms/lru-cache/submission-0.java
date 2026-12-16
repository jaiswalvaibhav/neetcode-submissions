class LRUCache {
    HashMap<Integer, Node> map;
    Node dummyStart, dummyEnd;
    int capacity;
    public LRUCache(int capacity) {
        this.dummyStart = new Node(0, 0);
        this.dummyEnd = new Node(0, 0);
        dummyStart.next=dummyEnd;
        dummyEnd.prev=dummyStart;
        this.capacity=capacity;
        this.map = new HashMap<>();
    }
    
    public int get(int key) {
        if(map.containsKey(key)){
            Node curr = map.get(key);
            // move the node 
            // delete it from current place
            deleteCurrNode(curr);
            // add it after dummyStart
            addNodeAtStart(curr);

            return curr.value;
        }
        else{
            return -1;
        }
    }
    
    public void put(int key, int value) {
        if(map.containsKey(key)){
            Node curr = map.get(key);
            curr.value= value;
            // move the node 
            // delete it from current place
            deleteCurrNode(curr);
            // add it after dummyStart
            addNodeAtStart(curr);
        }
        else{
            if(map.size()==capacity){
                // remove the key from hashmap
                map.remove(dummyEnd.prev.key);
                // remove the last node
                // Node temp = dummyEnd.prev.prev;
                deleteCurrNode(dummyEnd.prev);

                // add the new key to hashmap
                // add the node in the start
            }
            else{
                // add the new key to hashmap
                // add the node in the start
            }
            Node newNode = new Node(key, value);
            map.put(key, newNode);
            addNodeAtStart(newNode);

        }
    }

    // private void updateNodePlace(Node curr){
    //     // delete it from current place
    //     deleteCurrNode(curr);
    //     // add it after dummyStart
    //     addNodeAtStart(curr);
    // }

    private void deleteCurrNode(Node curr){
        // delete it from current place
        curr.prev.next= curr.next;
        curr.next.prev=curr.prev;
    }

    private void addNodeAtStart(Node curr){
        // add it after dummyStart
        Node temp = dummyStart.next;
        curr.next = temp;
        dummyStart.next = curr;
        curr.prev = dummyStart;
        temp.prev = curr;
    }
}

class Node{
    int key;
    int value;
    Node prev;
    Node next;

    public Node(int key, int value){
        this.key=key;
        this.value = value;
        this. prev = null;
        this.next = null;
    }
}
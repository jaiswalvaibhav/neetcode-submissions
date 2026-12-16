/*
Definition for a Node.
class Node {
    public int val;
    public List<Node> neighbors;
    public Node() {
        val = 0;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val) {
        val = _val;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val, ArrayList<Node> _neighbors) {
        val = _val;
        neighbors = _neighbors;
    }
}
*/

class Solution {
   
    public Node cloneGraph(Node node) {
        if(node==null)
            return null;
        HashMap<Integer, Node> map = new HashMap<>();
        dfs(node, map);

        return map.get(1);
    }

    private void dfs(Node node, HashMap<Integer, Node> map){
        if(map.containsKey(node.val))
            return;

        Node ans = new Node(node.val);
        map.put(node.val, ans);
        // System.out.print(node.val + " ");
        for(Node n: node.neighbors){            
            dfs(n, map);
            Node temp = map.get(n.val);
            ans.neighbors.add(temp);
        }
    }
}
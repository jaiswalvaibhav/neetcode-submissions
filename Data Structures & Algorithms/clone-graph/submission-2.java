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
        return dfs(node, map);
    }

    private Node dfs(Node node, HashMap<Integer, Node> map){
        if(map.containsKey(node.val))
            return map.get(node.val);

        Node ans = new Node(node.val);
        map.put(node.val, ans);
        // System.out.print(node.val + " ");
        for(Node n: node.neighbors){
            Node temp = dfs(n, map);
            ans.neighbors.add(temp);
        }

        return ans;
    }
}
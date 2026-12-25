class Solution {
    List<List<Integer>> adj;
    int[] ans;
    int[] visited;
    int count;
    /*
        Method 1: Topological Sorting using DFS (1st Submission)
        The outer loop already consists of iterating through all the elements one by one, irrespective of whether it has a prerequisite or not
        So basically, we should add the last element of the DFS firstly (i.e. start adding when there are no elements left in the DFS traversal), and then backtrack. And as we keep on completing the recursions of the DFS, we keep on adding the elements

        Method 2: Khan's Algorithm:
        note down the degree of all the nodes or basically the no. of dependencies of any node
        If 1 depends on 2 and on 0, i.e. 1->2; 1->0; So the in[1]=2. Similarly, for all the nodes

        Then start BFS on all nodes with in[i]=0 by putting them in the queue
        Each time, you remove the node, reduce the node value of the dependent node and check if the dependent node's in[j] becomes zero, if yes, then add it to q
        And so on till all the nodes are removed from the q

        Now, here to check when there is an infinite loop, you should check that if there were total n nodes and you remove more than that, i.e. there is a cycle or a loop due to inter-dependency 

    */
    public int[] findOrder(int numCourses, int[][] prerequisites) {
    
        adj = new ArrayList<>();

        for(int i=0;i<numCourses; i++){
            adj.add(new ArrayList<>());
        }
        for(int[] p:prerequisites){
            adj.get(p[0]).add(p[1]);
        }
        ans = new int[numCourses];
        visited = new int[numCourses];
        count=0;
        for(int i=0;i<numCourses; i++){
            if(visited[i]==0 && !dfs(i))
                return new int[0];
            
        }
        return ans;

    }

    private boolean dfs(int key){
        visited[key]=1;
        for(int val: adj.get(key)){
            if(visited[val]==0 && !dfs(val))
                return false;
            else if(visited[val]==1)
                return false;
        }
        visited[key]=2;
        ans[count]=key;
        count++;
        return true;

    }
}

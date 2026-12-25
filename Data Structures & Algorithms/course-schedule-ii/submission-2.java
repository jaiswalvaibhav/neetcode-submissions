class Solution {
    List<List<Integer>> adj;
    int[] ans, in;
    ArrayDeque<Integer> q;
    int count;
    /*
        Method 1: Topological Sorting using DFS (1st Submission)
        The outer loop already consists of iterating through all the elements one by one, irrespective of whether it has a prerequisite or not
        So basically, we should add the last element of the DFS firstly (i.e. start adding when there are no elements left in the DFS traversal), and then backtrack. And as we keep on completing the recursions of the DFS, we keep on adding the elements

        Method 2: Khan's Algorithm: (2nd submission)
        note down the in-degree of all the nodes or basically the no. of dependencies of any node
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

        in = new int[numCourses];
        for(int[] p:prerequisites){
            adj.get(p[1]).add(p[0]);
            in[p[0]]++;
        }

        ans = new int[numCourses];
        q = new ArrayDeque<>();
        count=0;
        for(int i=0;i<numCourses; i++){
            if(in[i]==0)
                q.offer(i);
        }

        while(!q.isEmpty()){
            int key = q.poll();
            ans[count]=key;
            count++;

            for(int val: adj.get(key)){
                if(--in[val]==0)
                    q.offer(val);
            }
        }
        if(count<numCourses)
            return new int[0];

        return ans;
    }
}

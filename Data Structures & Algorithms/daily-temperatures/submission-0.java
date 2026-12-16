class Solution {
    public int[] dailyTemperatures(int[] temp) {
        Deque<Integer> stack = new ArrayDeque<>();
        int n = temp.length;
        int[] ans = new int[n];
        for(int i=0;i<n;i++){
            while(!stack.isEmpty() && temp[i]>temp[stack.peekFirst()]){
                int index = stack.pollFirst();
                ans[index]=i-index;
            }
            stack.addFirst(i);
        }

        // while(!stack.isEmpty()){
        //     ans[stack.pollFirst()]=0;  
        // }

        return ans;
    }
}

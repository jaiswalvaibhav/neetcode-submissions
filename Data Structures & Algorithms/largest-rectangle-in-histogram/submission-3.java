class Solution {
    public int largestRectangleArea(int[] heights) {
        Deque<Integer> stack = new ArrayDeque<>();
        int maxArea = 0, currHeight;
        stack.push(-1);
        for(int i=0; i<heights.length+1;i++){
            if(i<heights.length)
                currHeight=heights[i];
            else
                currHeight = 0;

            while(stack.peek()!=-1 && currHeight<heights[stack.peek()]){
                int top = stack.pop();
                // r = i; l = stack.peek();
                maxArea = Math.max(maxArea, (i-stack.peek()-1)*heights[top]);
            }
            stack.push(i);
        }

        return maxArea;
    }
}

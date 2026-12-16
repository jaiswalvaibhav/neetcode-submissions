class Solution {
    public int maxArea(int[] heights) {
        int l=0, r=heights.length-1, max =0;
        while(l<r){
            max=Math.max(max, (r-l)*Math.min(heights[l], heights[r]));
            if( heights[l]<=heights[r])
                l++;
            else //if( heights[l]>heights[r])
                r--;
        }
        return max;
    }
}

class Solution {
    public int trap(int[] height) {

        // we can cal the area at a given index using:
        // Area[i] = min(l,r) - h[i] where l is the max length for i <= i and r is for  i >=i
        // Approach 1: We can cal l and r at each index using brute force
        // Approach 2: Using optimised approach, we can pre-calculate l and r and store it to use when we iterate the arrays
        // Approach 3: Further optimised approach will be to use just 2 pointers to cal l and r as we iterate thru indexes
        int n = height.length;
        int[] maxl = new int[n];
        int[] maxr = new int[n];
        // Since we dont want area to be negative, while calculating l max or r max, include the index itself too, s.t. if the height is max at i itself, lmax or rmax stores it and when we calc Are= min(l,r) - h[i], then it comes as 0 rather than negative values

        for (int i=0; i<n; i++){
            if(i>0)
                maxl[i] = Math.max(maxl[i-1], height[i]);
            else
                maxl[i] = height[i];
        }

        for (int i=n-1; i>=0; i--){
            if(i<n-1)
                maxr[i] = Math.max(maxr[i+1], height[i]);
            else
                maxr[i] = height[i];
        }
        int area =0;
        for(int i=0;i<n;i++){
            area += Math.min(maxl[i], maxr[i])*1 - height[i]*1;
        }

        return area;
    }
}

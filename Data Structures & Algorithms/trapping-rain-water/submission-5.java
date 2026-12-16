class Solution {
    public int trap(int[] height) {

        // we can cal the area at a given index using:
        // Area[i] = min(l,r) - h[i] where l is the max length for i <= i and r is for  i >=i
        // Approach 1: We can cal l and r at each index using brute force
        // Approach 2: Using optimised approach, we can pre-calculate l and r and store it to use when we iterate the arrays
        // Approach 3: Further optimised approach will be to use just 2 pointers to cal l and r as we iterate thru indexes
        int n = height.length;

        /* 
        // Approach 2:
        int[] maxl = new int[n];
        int[] maxr = new int[n];
        // Since we dont want area to be negative, while calculating l max or r max, include the index itself too, s.t. if the height is max at i itself, lmax or rmax stores it and when we calc Are= min(l,r) - h[i], then it comes as 0 rather than negative values

        int maxl=-1, maxr=-1;
        int area =0;
        for(int i=0;i<n;i++){

            area += Math.min(maxl, maxr)*1 - height[i]*1;
        }

        return area;
        */

        /*
        // Approach 3:
        In approach 2, we see that at each index, the answer was min(leftMax[i], rightMax[i]) - h[i]. Only the smaller of the two values ever mattered. The bigger one was computed but thrown away.
        If we knew which side was smaller, we wouldn’t need the other side’s exact value. That’s the key reframe: the problem only needs the min, not both values.
        */

        int maxl=-1, maxr=-1, area=0;
        int l=0, r=n-1;
        while(l<r){
            maxl = Math.max(height[l], maxl);
            maxr = Math.max(height[r],maxr);

            if(maxl<maxr){// i.e. at index l, maxl will definitely be < true maxr at index l, so we can calc the area at index = l;
                area += maxl - height[l];
                l++;
            }
            else{//maxl>maxr i.e. at index r, maxr will definitely be < true maxl at index r, so we can calc the area at index = r;
                area += maxr - height[r];
                r--;          
            }

        }

        return area;
    }
}

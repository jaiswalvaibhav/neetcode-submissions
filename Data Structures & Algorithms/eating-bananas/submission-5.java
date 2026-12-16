class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        // 1,4,3,2; 9 hrs; k per hour
        // 25, 10, 23, 4; 5 hrs; k per hour
        /*
            if(h==piles.length){
                return max(piles);
            }
            else{//h>piles.length
                4/hr: 4 hr
                3/hr: 5 hr
                2/hr: 6 hr
                1/hr: 10 hr

                25/hr: 4 hrs
                23/hr: 5 hrs
                22/hr: 6 hrs
                19/hr: 6 hr
                13/hr: 6 hrs
            }
        */
        int maxV = -1;
        for(int n: piles){
            maxV = Math.max(maxV, n);
        }

        int l=1, r=maxV, mid=r, ans=Integer.MAX_VALUE;
        while(l<=r){
            if(isTotalMoreThanh(mid, piles, h)){
                l=mid+1;
            }
            else{
                r=mid-1;
                ans = Math.min(ans, mid);
            }
            mid=(l+r)/2;
        }

        return ans;
        
    }

    private boolean isTotalMoreThanh(int n, int[] piles, int h){
        int total=0;
        for(int i: piles){
            total += (i+n-1)/n;
            if (total > h) 
                return true;
        }
        return total>h;
    }
}

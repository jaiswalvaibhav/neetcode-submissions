class Solution {
    public int maxProfit(int[] prices) {

        int l=prices[0], ans=0;

        for(int i =1; i<prices.length; i++){
            if(prices[i]>l){
                ans=Math.max(ans, prices[i]-l);
            }
            else{// prices[i]<l
                l=prices[i];
            }

        }
        return ans;
    }
}

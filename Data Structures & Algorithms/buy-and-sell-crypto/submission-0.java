class Solution {
    public int maxProfit(int[] prices) {

        if(prices.length==1){
            return 0;
        }
        
        int l=prices[0], window=0, ans=0;

        for(int i =1; i<prices.length; i++){
            if(prices[i]>l){
                ans=Math.max(ans, prices[i]-l);
            }
            else{
                l=prices[i];
            }

        }


        return ans;
        
    }
}

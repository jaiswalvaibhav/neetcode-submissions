class Solution {
    public int jump(int[] nums) {
        int maxReach=0,layerEnd=0, jump=0;
        // 0, 1, 2, 3, 4, 5
        // 2, 4, 1, 1, 1, 1
        for(int i=0; i<nums.length-1;i++){
            maxReach=Math.max(maxReach, i+nums[i]);
            if(i==layerEnd){
                layerEnd=maxReach;
                jump++;
            }

        }
        return jump;
    }
}

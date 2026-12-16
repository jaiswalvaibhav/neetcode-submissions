class Solution {
    public int jump(int[] nums) {
        int maxReach=0,layerEnd=0, jump=0;
        // 0, 1, 2, 3, 4, 5
        // 2, 4, 1, 1, 1, 1
        for(int i=0; i<nums.length;i++){
            maxReach=Math.max(maxReach, i+nums[i]);
            if(i==layerEnd){
                layerEnd=maxReach;
                if(i!=nums.length-1)
                    jump++;
                if(maxReach>=nums.length-1)
                    break;

            }

        }
        return jump;
    }
}

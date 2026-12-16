class Solution {
    public boolean canJump(int[] nums) {
        // Go right to left. Start with the last index as your goal, then ask whether each earlier index can reach the current goal. 
       // If it can, that index becomes the new goal. You can jump from index 0 only if the goal ends up at 0.

        if(nums.length==1){
            return true;
        }
        int target=nums.length-1;//4
        // [0,1,2,3,4]
        // [1,2,0,1,0]
        for(int i=nums.length-2;i>=0;i--){
            if(i+nums[i]>=target){
                target=i;
            }
        }

        return (target==0)?true:false;
    }
}

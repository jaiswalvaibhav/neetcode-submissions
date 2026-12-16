class Solution {
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        List<List<Integer>> ans = new ArrayList<>();
        recurse(nums, 0, target, new ArrayList<>(), ans);

        return ans;
    }

    private void recurse(int[] nums, int i, int target, List<Integer> curr, List<List<Integer>> ans){
        if(target==0){
            ans.add(new ArrayList<>(curr));
            return;
        }
        else if(target < 0 || i>=nums.length)
            return;

        // Add element 
        curr.add(nums[i]);
        recurse(nums, i, target-nums[i], curr, ans);

        // Remove element
        curr.remove(curr.size()-1);
        recurse(nums, i+1, target, curr, ans);
    }
}

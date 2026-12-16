class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> ans = new ArrayList<>();
        recurse(nums, 0, new ArrayList<Integer>(), ans);
        return ans;
    }

    private void recurse(int[] nums, int count, ArrayList<Integer> curr, List<List<Integer>> tempAns){

        tempAns.add(new ArrayList<>(curr));

        for(int i=count; i<nums.length; i++){
            if(i>count && nums[i]==nums[i-1])
                continue;
            
            curr.add(nums[i]);
            recurse(nums, i+1, curr, tempAns);

            curr.remove(curr.size()-1);
        }
    }
}

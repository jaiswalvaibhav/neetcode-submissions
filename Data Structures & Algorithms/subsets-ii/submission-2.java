class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums);
        Set<List<Integer>> tempAns = new HashSet<>();
        recurse(nums, 0, new ArrayList<Integer>(), tempAns);
        return new ArrayList<>(tempAns);
    }

    private void recurse(int[] nums, int count, ArrayList<Integer> curr, Set<List<Integer>> tempAns){
        if(count==nums.length){
            tempAns.add(new ArrayList<>(curr));
            return;
        }

        //add element
        curr.add(nums[count]);
        recurse(nums, count+1, curr, tempAns);

        //backtrack
        curr.remove(curr.size()-1);
        if(count<nums.length-1 && nums[count]==nums[count+1]){
            recurse(nums, count+2, curr, tempAns);
        }
        else
            recurse(nums, count+1, curr, tempAns);
    }
}

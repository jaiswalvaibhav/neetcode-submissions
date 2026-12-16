class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        // maintain an arraylist in which you will add or remove the elements on each index
        // Each addition goes to a recursive path for i+1 th index
        // Same element's reval also goes to another recursive for i+1 th index
        // once you have reached n length, append to ans's 2D list
        List<List<Integer>> ans = new ArrayList<>();
        recursion(nums, 0, new ArrayList<>(), ans);

        return ans;

    }

    private void recursion(int[] nums, int i, List<Integer> curr, List<List<Integer>> ans){
        if(i==nums.length){
            ans.add(new ArrayList<>(curr));
            return;
        }

        //Add element
        curr.add(nums[i]);
        recursion(nums, i+1, curr, ans);

        //Backtrack and use the excluded scenario in curr
        curr.remove(curr.size()-1);
        recursion(nums, i+1, curr, ans);
    }
}

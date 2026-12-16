class Solution {
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> ans = new ArrayList<List<Integer>>();
        boolean[] check = new boolean[nums.length];
        recurse(nums, check, 0, ans, new ArrayList<Integer>());
        return ans;
    }

    private void recurse(int[] nums, boolean[] check, int count, List<List<Integer>> ans, ArrayList<Integer> curr){
        if(count==nums.length){
            ans.add(new ArrayList<>(curr));
        }

        for(int i = 0; i<nums.length; i++){
            //add element
            if(!check[i]){
                curr.add(nums[i]);
                check[i]=true;
                count++;
                recurse(nums, check, count, ans, curr);
                //backtrack
                curr.remove(curr.size()-1);
                check[i]=false;
                count--;
            }
            
        }
    }
}

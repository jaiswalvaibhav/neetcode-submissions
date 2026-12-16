class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        Arrays.sort(candidates);
        List<List<Integer>> ans = new ArrayList<>();
        recurse(candidates, 0, target, new ArrayList<>(), ans);

        return ans;
    }

    private void recurse(int[] candidates, int index, int target, List<Integer> curr, List<List<Integer>> ans){

        if(target==0){
            ans.add(new ArrayList<>(curr));
            return;
        }
        else if(target<0)
            return;


        for(int i =index; i < candidates.length; i++){
            // Include ith ele
            if(i>index && candidates[i]==candidates[i-1]){
                continue;
            }
            
            curr.add(candidates[i]);
            recurse(candidates, i+1, target-candidates[i], curr, ans);

            // Remove ith ele
            curr.remove(curr.size()-1);
            // recurse(candidates, index+1, target, curr, ans);

        }
    }
}

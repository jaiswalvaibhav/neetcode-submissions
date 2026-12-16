class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);
        //[-4, -1, -1, 0, 1, 2]

        List<List<Integer>> ans = new ArrayList<>();

        int l, r;
        for(int i=0; i<nums.length; i++){
            if(i>0 && nums[i]==nums[i-1]){
                continue;
            }
            else{
                l=i+1;
                r = nums.length-1;
                while(l<r){
                    if(nums[i]+nums[l]+nums[r]>0){
                        r--;
                    }
                    else if(nums[i]+nums[l]+nums[r]<0){
                        l++;
                    }
                    else{
                        ans.add(new ArrayList<>(List.of(nums[i], nums[l], nums[r])));
                        l++;
                        r--;
                        while(l<r && nums[l-1]==nums[l]){
                            l++;
                        }
                    }
                }
            }
        }

        return ans;

    }
}

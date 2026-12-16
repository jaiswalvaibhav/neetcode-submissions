class Solution {
    public int canCompleteCircuit(int[] gas, int[] cost) {
        int total=0, start=0, cumSum=-1, diff;
        for(int i=0;i<gas.length;i++){
            if(cumSum<0){
                start=i;
                cumSum=0;
            }
            diff=gas[i]-cost[i];
            cumSum+=diff;
            total+=diff;
        }

        return total<0?-1:start;
    }
}

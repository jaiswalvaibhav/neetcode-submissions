class Solution {
    public int canCompleteCircuit(int[] gas, int[] cost) {
        int total=0, start=0, cumSum=0, diff;
        for(int i=0;i<gas.length;i++){
            diff=gas[i]-cost[i];
            cumSum+=diff;
            total+=diff;
            if(cumSum<0){
                start=i+1;
                cumSum=0;
            }
        }

        return total<0?-1:start;
    }
}

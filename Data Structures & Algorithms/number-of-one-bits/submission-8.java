class Solution {
    public int hammingWeight(int n) {
        int count =0;
        // while(n!=0){
        //     n=n&(n-1);// unsets last bit
        //     count++;
        // }

        while(n!=0){
            if((1&n)==1)
                count++;

            n=n>>1;
        }

        return count;
    }
}

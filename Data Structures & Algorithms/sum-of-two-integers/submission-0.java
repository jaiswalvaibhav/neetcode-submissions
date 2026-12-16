class Solution {
    public int getSum(int a, int b) {
        int xor =0;
        // a = 101, b = 011
        // 110, 010
        // 100, 100
        // 0000, 1000
        while(b!=0){ //, 
            int temp =a^b; // 1000
            b = (a&b) <<1; // 0000
            a=temp; // 1000
        }
        return a;
    }
}

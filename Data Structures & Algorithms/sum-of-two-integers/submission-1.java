class Solution {
    public int getSum(int a, int b) {
        int xor =0;
        // a = 101, b = 011
        // 110, 010
        // 100, 100
        // 0000, 1000
        while(b!=0){
            int sum =a^b;
            b = (a&b) <<1; // carry
            a=sum;
        }
        return a;
    }
}

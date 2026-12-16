class Solution {
    public int leastInterval(char[] tasks, int n) {
        /*
        Approach 1:
        Idea: The most frequent task decides the minimum time. Everything else slots into the gaps it leaves.

        Steps:

        Count the frequency of each task (array of size 26).
        Let f = the max frequency.
        Let k = how many tasks have frequency f.
        Build the skeleton for the max task A: A _ _ | A _ _ | A
        f-1 blocks, each of size n+1
        plus a last row of k tasks (the max-frequency ones)
        Skeleton length = (f-1)*(n+1) + k
        Answer = max(tasks.length, skeleton length)
        */

        int[] count = new int[26];
        for(char c:tasks){
            count[c-'A']++;
        }
        int f = 0; //max freq
        int k = 1; // no of tasks having highest freq f
        for(int i:count){
            if(i>f){
                f=i;
                k=1;
            }
            else if(i==f){
                k++;
            }
        }

        return Math.max(tasks.length, (f-1)*(n+1)+k);


    }
}

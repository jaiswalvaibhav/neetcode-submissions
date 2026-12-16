class Solution {
    public int characterReplacement(String s, int k) {
        // Approach A: Brut Force
        /*
        Use 2 pointers i, j and an array of length 26 to keep tracking the frequency count of chars
        Now, start with i =0 and i=j till j<n
        At each j, we need to calc, at max k replacements that will make longest substring with single char
        So, basically if we trace the max frequency element and remove it from the length to see if the remaining elements <=k
        i.e. len - maxfreq <= k and then we record the max len that suits our condition at different i from i =0 to n-1
        */

        // Approach A: Optimised approach using sliding window
        /*
        Use 2 pointers i, j and an array of length 26 to keep tracking the frequency count of chars
        Now, start with i =0 and i=j till j<n
        At each j, we need to calc, at max k replacements that will make longest substring with single char
        So, basically if we trace the max frequency element and remove it from the length to see if the remaining elements <=k
        i.e. len - maxfreq <= k and then we record the max len but here, once we reach (len - maxfreq > k), we increase i rather than redoing everything from i=1 and i=j;
        Rather, we increase i and check if the len increases and len - maxfreq becomes <=k,
        if not, we increase j again; thus maintaining the length of the window or the len (i.e. j-i+1). This is because there is no point in calculating over smaller lengths as we already have the max len ans. If still len - maxfreq >k, we again increase i;
        then continue the same till j<n;
        */


        // Implementation
        // xbbxx, k=at most 2; longest substring

        // Brute force: n^2. 
        // Start from each i and check if from j=i to n-1
        // try to calc the max replacement till j
        // for that we need to keep tracking max frequency - use a hashmap
        // so for each j, if (window length - max freq) <= k then update longest length substring

        int[] map = new int[26];
        int ans =0;
        int i=0, maxFreq=0;
        for(int j=0; i<s.length() && j<s.length() && i<=j;j++){
            char c = s.charAt(j);
            map[c-'A']++;
            maxFreq = Math.max(map[c-'A'], maxFreq);

            if(j-i+1-maxFreq>k){
                char x = s.charAt(i);
                map[x-'A']--;
                // maxFreq=0;
                // for(int count:map)
                //     maxFreq=Math.max(maxFreq, count);
                i++;
            }
            ans = Math.max(ans, j-i+1);
        }

        return ans;

    }
}

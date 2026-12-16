class Solution {
    public String minWindow(String s, String t) {
        /*
            int[] count = new int[128];// there are standard 128 chars in ASCII
            count all the chars and the length of t // say xyz
            Now start a counter=0, and start iterating on s
            Since, we need to find the min size substring, we need to maintain a window or use 2 pointers:
            If we are keep seeing elements, maintain count[c]--; if(count[c]>=0) ->(counter++); i.e. we found an element of t & reduced the count in count array
            Then keep reducing the count array. Once we get counter==len(t), store the maxLen = current index - start+1;
            Now, we have found the first legit answer. At this stage all the count[c] will be updated with t's chars
            Now we need to check futher in the array if any shorter substring exists
            Here we need to maintain the vaild window.

            From keep increasing the left pointer from start=0, and add back the count in count array as you remove the element
            if (count>0) after increment, counter--;
            if counter<len(t), we increase the right pointer as we did above and keep reducing count[c]. So on and so forth until we find counter==len(t), then we compare the length and store the min length

        */

        int[] count = new int[128];
        for(char c: t.toCharArray()){
            count[c]++;
        }

        int counter = 0, minLen=Integer.MAX_VALUE, start=0, ansIndex=0;
        // s = OUZODYXAZV
        // t = XYZZ
        for(int i=0; i<s.length();i++){
            char c = s.charAt(i);
            count[c]--;
            if(count[c]>=0){
                counter++;
            }
            while(counter==t.length()){
                if(i-start+1<minLen){
                    ansIndex=start;
                    minLen=i-start+1;
                }
                char l = s.charAt(start);
                count[l]++;
                if(count[l]>0){
                    counter--;
                }
                start++;
            }
        }
        return minLen!=Integer.MAX_VALUE?s.substring(ansIndex, ansIndex+minLen):"";
    }
}

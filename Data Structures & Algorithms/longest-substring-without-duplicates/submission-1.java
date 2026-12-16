class Solution {
    public int lengthOfLongestSubstring(String s) {
        HashMap<Character, Integer> map = new HashMap<>();
        int left=0, ans=0, size=0;
        for(int i=0; i<s.length();i++){
            if(!map.containsKey(s.charAt(i))){
                map.put(s.charAt(i), i);
                size++;
            }
            else{
                // pwdd, abba
                int index = map.get(s.charAt(i));//0
                if(index>=left){
                    ans=Math.max(ans, size);

                    size=size-(index-left+1);
                    left=index+1;

                    map.put(s.charAt(i), i);
                    size++;
                }
                else{// if(index< left){
                    map.put(s.charAt(i), i);
                    size++;
                }
            }
        }
        ans=Math.max(ans, size);

        return ans;
    }
}

class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        // ["act","pots","tops","cat","stop","hat"]
        // ["act","opst","opst","act","opst","hat"]
        // []
        // 26 sized array
        // HashMap

        // Brute force:
        // take one string add it in the group and then find the anagram across the list by sorting the string and comparing. If it is, add it to the group and mark it as used. Do the same for all the strings till n. So, t.c. O(n^2*mlogm) where m is the max size of string and n is the length of the string array

        // Optimised approach: 
        // Use hashmap of <String, List<String>> where string value is calculated by:
        
        // 1) using sorting each string and then storing it in the hashmap: T.C. = O(n*mlogm)
        // 2) using an array of 26 length and then converted to string. If the value is same, add it in the hashmap's list<string>: T.C. O(n*m)
        int n = strs.length;
        int[] used = new int[n];
        String sortedString;
        HashMap<String, List<String>> map = new HashMap<>();
        for(int i=0; i<n; i++){
            used[i]=1;
            char[] c = strs[i].toCharArray();
            Arrays.sort(c);
            sortedString = new String(c);
            map.computeIfAbsent(sortedString, k -> new ArrayList<>()).add(strs[i]);

        }

        // map to list of list
        return new ArrayList<>(map.values());

    }
}

class Solution {
    public List<String> letterCombinations(String digits) {

        List<String> ans = new ArrayList<>();
        if(digits.length()==0){
            return ans;
        }

        HashMap<Character, String> map = new HashMap<>();
        map.put('2',"abc");
        map.put('3',"def");
        map.put('4',"ghi");
        map.put('5',"jkl");
        map.put('6',"mno");
        map.put('7',"pqrs");
        map.put('8',"tuv");
        map.put('9',"wxyz");

        recurse(digits, 0, new StringBuilder(), ans, map);
        return ans;   
    }

    private void recurse(String digits, int index, StringBuilder curr, List<String> ans, HashMap<Character, String> map ){
        // base case: if index == digits.length()
        if(index == digits.length()){
            ans.add(curr.toString());
            return;
        }

        //choose digit at current index and iterate over the elements
        char d = digits.charAt(index);
        for(char c: map.get(d).toCharArray()){
            curr.append(c);
            recurse(digits, index+1, curr, ans, map);
            curr.setLength(curr.length()-1);
        }
        //backtrack
    }

}

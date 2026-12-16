class Solution {
    public boolean isValid(String s) {

        int n = s.length();
        if(s.length()%2!=0){
            return false;
        }

        HashMap<Character, Character> map = new HashMap<>();
        map.put('(', ')');
        map.put('{', '}');
        map.put('[', ']');

        // ([{}])
        // [()]({})
        // ()][
        // ((
        Stack<Character> stack = new Stack<>();
        for(char c: s.toCharArray()){
            if(c=='{' || c=='[' || c=='('){
                stack.push(c);
            }
            else if(stack.isEmpty() || !map.get(stack.pop()).equals(c)){
                    return false;
            }
        }
        return stack.isEmpty();
    }
}

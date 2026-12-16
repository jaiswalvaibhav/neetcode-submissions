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
        for(int i=0; i<n; i++){
            char c = s.charAt(i);
            if(map.containsKey(c)){
                stack.push(c);
            }
            else if(stack.size()>0 && map.get(stack.peek()).equals(c)){
                    stack.pop();
            }
            else{
                return false;
            }
        }
        return stack.isEmpty();
    }
}

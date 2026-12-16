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
            if(map.containsKey(s.charAt(i))){
                stack.push(s.charAt(i));
            }
            else if(stack.size()>0 && map.get(stack.peek()).equals(s.charAt(i))){
                    stack.pop();
            }
            else{
                return false;
            }
        }
        if(stack.size()==0)
            return true;
        else
            return false;
    }
}

class Solution {

    public int evalRPN(String[] tokens) {
        Deque <Integer> s = new ArrayDeque<>();
        int temp1, temp2;
        for(int i =0;i<tokens.length;i++){
            if(tokens[i].equals("+")){
                temp1 = s.pollFirst();
                temp2 = s.pollFirst();
                s.addFirst(temp2+temp1);
            }
            else if(tokens[i].equals("-")){
                temp1 = s.pollFirst();
                temp2 = s.pollFirst();
                s.addFirst(temp2-temp1);
            }
            else if(tokens[i].equals("*")){
                temp1 = s.pollFirst();
                temp2 = s.pollFirst();
                s.addFirst(temp2*temp1);
            }
            else if(tokens[i].equals("/")){
                temp1 = s.pollFirst();
                temp2 = s.pollFirst();
                s.addFirst(temp2/temp1);
            }
            else{
                s.addFirst(Integer.parseInt(tokens[i]));
            }
        }

        return s.pollFirst();
    }
}

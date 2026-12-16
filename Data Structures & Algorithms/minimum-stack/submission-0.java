class MinStack {

    Deque<Integer> stack;
    Deque<Integer> minStack;
    // pollFirst, addFirst, peekFirst, isEmpty, size
    public MinStack() {
        stack = new ArrayDeque<>();
        minStack = new ArrayDeque<>();
    }
    
    public void push(int val) {
        stack.addFirst(val);
        Integer min = minStack.peekFirst();
        if(min!=null){
            if(min>=val)
                minStack.addFirst(val);
        }
        else{
            minStack.addFirst(val);
        }
    }
    
    public void pop() {
        Integer curr = stack.pollFirst();
        if(minStack.peekFirst().equals(curr))
            minStack.pollFirst();
    }
    
    public int top() {
        return stack.peekFirst();
    }
    
    public int getMin() {
        return minStack.peekFirst();
    }
}
